from socket import socket, AF_INET, SOCK_STREAM
from struct import Struct
import datetime

server_addr = ('localhost', 10000)

packer = Struct('7s')

with socket(AF_INET, SOCK_STREAM) as server:
	server.bind(server_addr)
	server.listen(1)

	client, client_addr = server.accept()
	print('Connected by', client_addr)

	data = client.recv(packer.size)

	if (data.decode() == 'getDate'):
		print('Date is', data.decode())
		resp = packer.pack(datetime.now().isoformat())
		client.sendall(resp)
	
	client.close()
	