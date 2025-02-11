import json
import math

percent = {
	5: 0.85,
	4: 0.75,
	3: 0.60,
	2: 0.50
}

def needed_for(grade, hf, zh):
	return (percent[grade] - hf * 0.33 - zh * 0.33) / 0.33

def perc_to_points(perc, max, min_perc):
	point = perc * max
	if point > max:
		return "Reménytelen"
	elif point < math.ceil(max * min_perc):
		return math.ceil(max * min_perc)
	else:
		return math.ceil(point)

with open('input.json', 'r') as f:
	data = json.load(f)
	hf = data['haziPont']['elert'] / data['haziPont']['max']
	zh = data['zhPont']['elert'] / data['zhPont']['max']
	mn_max = data['mininetPont']['max']
	mn_min = data['mininetPont']['minimum']
	for i in percent.keys():
		print(f"{i}: {perc_to_points(needed_for(i, hf, zh), mn_max, mn_min)}")
