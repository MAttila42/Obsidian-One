from socket import socket, AF_INET, SOCK_STREAM

server_addr = ('localhost', 10000)

with socket(AF_INET, SOCK_STREAM) as server:
	server.bind(server_addr)
	server.listen(2)

	while True:
		client, client_addr = server.accept()
		print('Connected by', client_addr)

		data = client.recv(200)
		print('Received', data.decode())

		client.sendall(b'Hello client') # b'' == .encode()
		client.close()
