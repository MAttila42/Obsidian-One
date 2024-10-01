from socket import socket, AF_INET, SOCK_STREAM
from select import select
from time import sleep

server_addr = ('localhost', 10000)

with socket(AF_INET, SOCK_STREAM) as client:
  client.connect(server_addr)

  for i in range(5):
    client.sendall(f'Hello, server! {str(i)}'.encode())
    data = client.recv(200)
    print('Received:', data.decode())
    sleep(1)
