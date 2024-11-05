import hashlib
from socket import socket, AF_INET, SOCK_STREAM
from sys import argv

if (len(argv) < 7):
  print("Usage: python netcopy_cli.py <srv_ip> <srv_port> <chsum_srv_ip> <chsum_srv_port> <file_id> <file_path>")
  exit(1)

server_addr = (argv[1], int(argv[2]))
chsum_server_addr = (argv[3], int(argv[4]))

file_id = argv[5]
file_path = argv[6]

with socket(AF_INET, SOCK_STREAM) as server, \
     socket(AF_INET, SOCK_STREAM) as chsum_server, \
     open(file_path, 'rb') as file:
  server.connect(server_addr)
  chsum_server.connect(chsum_server_addr)

  m = hashlib.md5()
  data = file.read(500)
  while data:
    m.update(data)
    server.send(data)
    data = file.read(500)
  
  hash = m.hexdigest()
  chsum_server.send(f'BE|{file_id}|60|{len(hash)}|{hash}'.encode())
  resp = chsum_server.recv(500)
