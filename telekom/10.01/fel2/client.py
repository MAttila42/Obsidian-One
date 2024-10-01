from socket import socket, AF_INET, SOCK_STREAM
from struct import Struct

server_addr = ('localhost', 10000)

packer = Struct('iic')
packer_resp = Struct('f')

a = int(input('a = '))
op = input('operator: ')
b = int(input('b = '))

u_data = (a, b, op.encode())
data = packer.pack(*u_data)

with socket(AF_INET, SOCK_STREAM) as client:
  client.connect(server_addr)
  client.sendall(data)
  resp = client.recv(packer_resp.size)
  x = packer_resp.unpack(resp)[0]
  print('Result is', x)
