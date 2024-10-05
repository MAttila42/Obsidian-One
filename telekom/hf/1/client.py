import sys
import json

counter = 1
reserves = []

def get_free_circuits(demand, circuits, links):
  result = []
  
  possible_circuits = filter(lambda circuit: \
    circuit[0] == demand['end-points'][0] and \
    circuit[len(circuit) - 1] == demand['end-points'][1], \
    circuits)
  
  for circuit in possible_circuits:
    is_free = True
    for i in range(len(circuit) - 1):
      link = next(filter(lambda l: l['points'][0] == circuit[i] and l['points'][1] == circuit[i + 1], links))
      if link['capacity'] < demand['demand']:
        is_free = False
        break
    if is_free:
      result.append(circuit)
  
  return result

file_path = sys.argv[1]
with open(file_path, 'r') as f:
  data = json.load(f)
  for st in range(1, data['simulation']['duration']):
    demands = data['simulation']['demands']
    free_ups = filter(lambda demand: st == demand['end-time'], demands)
    for demand in free_ups:
      print(f'{counter}. igény felszabadítás: {demand['end-points'][0]}<->{demand['end-points'][1]} st:{st}')

      reserve = next(filter(lambda r: r['demand'] == demand, reserves))
      for i in range(len(reserve['circuit']) - 1):
        index = data['links'].index(next(filter(lambda l: l['points'][0] == reserve['circuit'][i] and l['points'][1] == reserve['circuit'][i + 1], data['links'])))
        data['links'][index]['capacity'] += demand['demand']
      reserves.remove(reserve)

      counter += 1

    for demand in filter(lambda demand: st == demand['start-time'], demands):
      free_circuits = get_free_circuits(demand, data['possible-circuits'], data['links'])
      if len(free_circuits) > 0:
        print(f'{counter}. igény foglalás: {demand['end-points'][0]}<->{demand['end-points'][1]} st:{st} - sikeres')

        for i in range(len(free_circuits[0]) - 1):
          index = data['links'].index(next(filter(lambda l: l['points'][0] == free_circuits[0][i] and l['points'][1] == free_circuits[0][i + 1], data['links'])))
          data['links'][index]['capacity'] -= demand['demand']
        
        reserves.append({
          'demand': demand,
          'circuit': free_circuits[0],
        })
      else:
        print(f'{counter}. igény foglalás: {demand['end-points'][0]}<->{demand['end-points'][1]} st:{st} - sikertelen')
        data['simulation']['demands'].remove(demand)
      counter += 1
