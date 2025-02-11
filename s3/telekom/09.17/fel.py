import socket
import struct
import sys

packer = struct.Struct('20si')

if len(sys.argv) < 2:
    print(socket.gethostname())
for i in range(1, len(sys.argv) - 1):
    recType = sys.argv[i]
    if recType not in ["domain", "port"]:
        continue
    recNum = int(sys.argv[i + 1])
    with open('domainPort.bin', 'rb') as f:
        f.seek((recNum - 1) * packer.size)
        data = f.read(packer.size)
        unpacked_data = packer.unpack(data)
        if recType == "domain":
            print(socket.gethostbyname(unpacked_data[0].decode().strip("\x00")))
        elif recType == "port":
            print(socket.getservbyport(unpacked_data[1]))
