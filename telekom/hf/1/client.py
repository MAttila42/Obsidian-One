import sys
import json

links = []
st = 1

file_path = sys.argv[1]
with open(file_path, 'r') as f:
  data = json.load(f)
  for link in data['links']:
    links.append(link)
  for demand in data['simulation']['demands']:
    circuits = filter(lambda circuit: circuit[0] == demand['end-points'][0] and circuit[len(circuit) - 1] == demand['end-points'][1], data['possible-circuits'])
    for circuit in circuits:
      for i in range(len(circuit) - 1):
        links = filter(lambda link: link['points'][0] == circuit[i] and link['points'][1] == circuit[i + 1] and link['capacity'] >= demand['demand'], links)
        for link in data['links']:
          data['links']
    st += 1
