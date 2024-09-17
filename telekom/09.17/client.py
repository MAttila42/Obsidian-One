import sys
import json

link_usage = {}

file_path = sys.argv[1]
with open(file_path, 'r') as f:
    data = json.load(f)
    for demand in data['simulation']['demands']:
        for circuit in data['circuits']:
            if circuit[0] == demand['end-points'][0] and circuit[len(circuit) - 1] == demand['end-points'][1]:
                
                pass
