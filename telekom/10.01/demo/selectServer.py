from socket import socket, AF_INET, SOCK_STREAM
from select import select

server_addr = ('', 10000)

with socket(AF_INET, SOCK_STREAM) as server:
  inputs = [server]
  server.bind(server_addr)
  server.listen(2)

  while True:
    timeout = 1
    r, w, e = select(inputs, inputs, inputs, timeout)

    if not (r or w or e):
      continue

    for s in r:
      if s is server:
        client, client_addr = s.accept()
        print('Accepted connection from', client_addr)
        inputs.append(client)
      else:
        data = s.recv(200)
        if not data:
          print('Client disconnected', s.getpeername())
          inputs.remove(s)
          s.close()
        else:
          print('Received:', data.decode())
          s.sendall(b'Hello, client!')
