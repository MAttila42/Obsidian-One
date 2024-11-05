from socket import socket, AF_INET, SOCK_STREAM
from struct import Struct

server_addr = ('oktnb147.inf.elte.hu', 11224)

packer_send1 = Struct('10s6s20s')
packer_resp = Struct('10s100s')
packer_send2 = Struct('3s')

with socket(AF_INET, SOCK_STREAM) as client:
  client.connect(server_addr)
  
  client.sendall(packer_send1.pack(b'TCPKliens', b'X5TGH1', b'ceqru0yog54qj6k4'))
  status, resp = packer_resp.unpack(client.recv(packer_resp.size))
  resp_dec = resp.decode()
  print(resp_dec)

  short = f'{resp_dec[0]}{resp_dec[4]}{resp_dec[4]}'
  client.sendall(packer_send2.pack(short.encode()))
  status, resp = packer_resp.unpack(client.recv(packer_resp.size))
  print(resp.decode())
