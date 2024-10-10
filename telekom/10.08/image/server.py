from socket import socket, AF_INET, SOCK_DGRAM

server_addr = ('', 10000)

with socket(AF_INET, SOCK_DGRAM) as server:
  with open('recieve.jpg', 'wb') as file:
    server.bind(server_addr)

    data, client_addr = server.recvfrom(200)
    while data != b'':
      file.write(data)
      server.sendto(b'OK', client_addr)
      data, client_addr = server.recvfrom(200)
