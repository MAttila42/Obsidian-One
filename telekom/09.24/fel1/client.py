from socket import socket, AF_INET, SOCK_STREAM
from struct import Struct

server_addr = ('localhost', 10000)

packer = Struct('7s')

with socket(AF_INET, SOCK_STREAM) as server:
	server.connect(server_addr)
	data = packer.pack('getDate')
	server.sendall(data)
	resp = server.recv(packer.size)
	print('Date is', resp.decode())
