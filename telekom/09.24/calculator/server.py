from socket import socket, AF_INET, SOCK_STREAM
from struct import Struct

server_addr = ('localhost', 10000)

packer = Struct('iic')
packer_resp = Struct('f')

with socket(AF_INET, SOCK_STREAM) as server:
	server.bind(server_addr)
	server.listen(1)

	client, client_addr = server.accept()
	print('Connected by', client_addr)

	data = client.recv(packer.size)
	
	a, b, op = packer.unpack(data)
	print(a, op.decode(), b)
	x = eval(str(f'{a} {op.decode()} {b}'))
	print('Result is', x)
	
	resp = packer_resp.pack(x)
	client.sendall(resp)
	client.close()
