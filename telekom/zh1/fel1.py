from socket import socket, AF_INET, SOCK_DGRAM
from struct import Struct

server_addr = ('oktnb147.inf.elte.hu', 11235)

packer_send1 = Struct('10s6s20s')
packer_resp = Struct('10s100s')
packer_send2 = Struct('3s')

with socket(AF_INET, SOCK_DGRAM) as client:
  client.sendto(packer_send1.pack(b'UDPKliens', b'X5TGH1', b'bco8u0r7z030jvq5'), server_addr)
  data, _ = client.recvfrom(packer_resp.size)
  status, resp = packer_resp.unpack(data)
  resp_dec = resp.decode()
  print(resp_dec)

  short = f'{resp_dec[0]}{resp_dec[3]}{resp_dec[5]}'
  client.sendto(packer_send2.pack(short.encode()), server_addr)
  data, _ = client.recvfrom(packer_resp.size)
  status, resp = packer_resp.unpack(data)
  print(resp.decode())
