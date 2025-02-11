from socket import socket, AF_INET, SOCK_STREAM
from select import select
from struct import Struct

server_addr = ('localhost', 10000)

packer = Struct('iic')
packer_resp = Struct('f')

with socket(AF_INET, SOCK_STREAM) as server:
  inputs = [server]
  server.bind(server_addr)
  server.listen(1)

  while True:
    timeout = 1
    r, w, e = select(inputs, inputs, inputs, timeout)

    if not (r or w or e):
      continue

    for s in r:
      if s is server:
        client, client_addr = s.accept()
        print('Connected by', client_addr)
        inputs.append(client)
      else:
        data = s.recv(packer.size)
        if not data:
          print('Client disconnected', s.getpeername())
          inputs.remove(s)
          s.close()
        else:
          a, b, op = packer.unpack(data)
          print(a, op.decode(), b)
          x = eval(str(f'{a} {op.decode()} {b}'))
          print('Received:', data.decode())
          resp = packer_resp.pack(x)
          client.sendall(resp)
