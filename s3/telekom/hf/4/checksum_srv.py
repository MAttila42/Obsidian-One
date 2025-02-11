from select import select
from socket import socket, AF_INET, SOCK_STREAM
from sys import argv
import time

if (len(argv) < 3):
  print("Usage: python checksum_srv.py <ip> <port>")
  exit(1)

server_addr = (argv[1], int(argv[2]))

checksums = {}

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
        data = s.recv(500)
        if not data:
          inputs.remove(s)
          s.close()
        else:
          for id in list(checksums):
            if time.time() > checksums[id]['exp']:
              del checksums[id]
          
          m = data.decode().split('|')
          match m[0]:
            case 'BE':
              id = m[1]
              val_sec = m[2]
              exp = time.time() + int(val_sec)
              chsum_len = m[3]
              chsum = m[4]
              
              checksums[id] = {
                'exp': exp,
                'chsum_len': chsum_len,
                'chsum': chsum
              }
              s.send(b'OK')
            case 'KI':
              id = m[1]
              if id in checksums:
                s.send(f'{checksums[id]["chsum_len"]}|{checksums[id]["chsum"]}'.encode())
              else:
                s.send(b'0|')
