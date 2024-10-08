from socket import socket, AF_INET, SOCK_DGRAM

server_addr = ('localhost', 10000)

with socket(AF_INET, SOCK_DGRAM) as client:
  with open('send.jpg', 'rb') as file:
    data = file.read(200)
    while data:
      client.sendto(data, server_addr)
      data = file.read(200)
      client.recvfrom(200)
    client.sendto(b'', server_addr)
