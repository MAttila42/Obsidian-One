from socket import socket, AF_INET, SOCK_STREAM
from select import select
from struct import Struct

server_addr = ('localhost', 12000)

packer_recv = Struct('20si?')
packer_send = Struct('10s')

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
        print('Accepted connection from', client_addr)
        inputs.append(client)
      else:
        data = s.recv(packer_recv.size)
        if not data:
          print('Client disconnected', s.getpeername())
          inputs.remove(s)
          s.close()
        else:
          msg, n, b = packer_recv.unpack(data)
          msg_dec = msg.decode()
          if b:
            msg_dec = msg_dec[:n]
          else:
            msg_dec = msg_dec[-n:]
          print('Sending:', msg_dec)
          s.sendall(packer_send.pack(msg_dec.encode()))
