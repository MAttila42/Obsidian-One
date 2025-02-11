from random import randint
from select import select
from socket import socket, AF_INET, SOCK_STREAM
from struct import Struct
from sys import argv

if (len(argv) < 3):
  print("Usage: python server.py <server_ip> <server_port>")
  exit(1)

# random number from 1 to 100
number = randint(1, 100)
over = False

server_addr = (argv[1], int(argv[2]))
packer = Struct('ci')

with socket(AF_INET, SOCK_STREAM) as server:
  inputs = [server]
  server.bind(server_addr)
  server.listen()

  while True:
    timeout = 1
    r, w, e = select(inputs, inputs, inputs, timeout)
    
    if not (r or w or e):
      continue

    for s in r:
      if s is server:
        client, client_addr = s.accept()
        inputs.append(client)
      else:
        data = s.recv(packer.size)
        if not data:
          inputs.remove(s)
          s.close()
        elif over:
          s.sendall(packer.pack(b'V', 0))
        else:
          op, num = packer.unpack(data)
          match op:
            case b'>':
              s.sendall(packer.pack(b'I' if number > num else b'N', 0))
            case b'<':
              s.sendall(packer.pack(b'I' if number < num else b'N', 0))
            case b'=':
              s.sendall(packer.pack(b'Y' if number == num else b'K', 0))
              over = number == num
