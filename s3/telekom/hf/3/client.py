from socket import socket, AF_INET, SOCK_STREAM
from struct import Struct
from sys import argv

if (len(argv) < 3):
  print("Usage: python client.py <server_ip> <server_port>")
  exit(1)

server_addr = (argv[1], int(argv[2]))
packer = Struct('ci') 

with socket(AF_INET, SOCK_STREAM) as client:
  client.connect(server_addr)
  
  low = 1
  high = 100
  while low < high:
    print(f'\n[{low}, {high}]')
    mid = (low + high) // 2
    client.sendall(packer.pack(b'>', mid))
    print('Sent: >', mid)
    data = client.recv(packer.size)
    res, _ = packer.unpack(data)
    if res == b'I':
      print('True')
      low = mid + 1
    elif res == b'N':
      print('False')
      high = mid
    else:
      break
  
  print(f'\nGuess is {low}')
  client.sendall(packer.pack(b'=', low))
  data = client.recv(packer.size)
  res, _ = packer.unpack(data)
  if res == b'Y':
    print('Number is', low)
  elif res == b'V':
    print('Game over')
  else:
    print('Number not found')
