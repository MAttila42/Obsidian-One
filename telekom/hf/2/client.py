from struct import Struct
from sys import argv

if len(argv) < 5:
  print('Not enough arguments')
  exit(1)

packers = [
  Struct('?c9s'),
  Struct('9sif'),
  Struct('fc?'),
  Struct('9s?i')
]

for i in range(4):
  with open(argv[i + 1], 'rb') as f:
    data = f.read(packers[i].size)
    print(packers[i].unpack(data))

packers = [
  Struct('13si?'),
  Struct('f?c'),
  Struct('i11sf'),
  Struct('ci14s')
]

values = [
  (b'elso', 53, True),
  (56.5, False, b'X'),
  (44, b'masodik', 63.9),
  (b'Z', 75, b'harmadik')
]

for i in range(4):
  print(packers[i].pack(*values[i]))
