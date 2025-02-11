from socket import socket, AF_INET, SOCK_STREAM

server_addr = ('localhost', 10000)

with socket(AF_INET, SOCK_STREAM) as client, \
	socket(AF_INET, SOCK_STREAM) as client2, \
	socket(AF_INET, SOCK_STREAM) as client3:
	client.connect(server_addr)
	client2.connect(server_addr)
	client3.connect(server_addr)
    
	client.sendall(b'Hello server')
	data = client.recv(200)
	print('Received', data.decode())

	client2.sendall(b'Hello server')
	data = client2.recv(200)
	print('Received', data.decode())
