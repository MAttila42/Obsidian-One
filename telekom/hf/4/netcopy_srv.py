import hashlib
from socket import socket, AF_INET, SOCK_STREAM
from sys import argv

if (len(argv) < 7):
  print("Usage: python netcopy_srv.py <srv_ip> <srv_port> <chsum_srv_ip> <chsum_srv_port> <file_id> <file_path>")
  exit(1)

server_addr = (argv[1], int(argv[2]))
chsum_server_addr = (argv[3], int(argv[4]))

file_id = argv[5]
file_path = argv[6]

with socket(AF_INET, SOCK_STREAM) as server, \
     socket(AF_INET, SOCK_STREAM) as chsum_server, \
     open(file_path, 'wb') as file:
  server.bind(server_addr)
  server.listen()

  chsum_server.connect(chsum_server_addr)
  client, client_addr = server.accept()

  m = hashlib.md5()
  data = client.recv(500)
  while data:
    m.update(data)
    file.write(data)
    data = client.recv(500)
  
  hash = m.hexdigest()
  chsum_server.send(f'KI|{file_id}'.encode())
  resp = chsum_server.recv(500)
  chsum_len, chsum = resp.decode().split('|')
  if chsum_len == '0':
    print('CSUM CORRUPTED')
  elif chsum_len == str(len(hash)) and chsum == hash:
    print('CSUM OK')
  else:
    print('CSUM CORRUPTED')
