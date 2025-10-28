Algorithm - 1
Design of LAN for 5 Laboratories
Identify Requirements:
Determine the number of computers, printers, and other devices in each of the 5 laboratories.

Select Network Topology:
Choose a star topology for easy management and scalability (each lab connected to a central switch).

Assign Network Devices:
Provide each lab with one switch, and connect all switches to a central router for interdepartmental communication.

IP Address Planning:
Allocate a unique IP address range (subnet) for each lab to avoid address conflicts.

Physical Connection Setup:
Connect computers to the lab switch using Ethernet cables (Cat6), and connect all switches to the central router.

Configure Devices:

Set up IP addresses for all computers.

Configure router interfaces for inter-lab connectivity.

Test Connectivity:
Use commands like ping or a Packet Tracer simulation to check communication between computers across different labs.

Show Simulated Output:
Display the successful ping results and overall network diagram in the simulation tool (e.g., Cisco Packet Tracer) showing data transfer between labs.

Algorithm - 2

CRC and Checksum for Error Detection and Correction
Select File for Transmission:
Choose a file (e.g., .jpeg, .txt, or .csv) that needs to be transmitted over the network.

Read File Data:
Convert the file’s content into binary or byte format suitable for processing.

Apply Checksum Algorithm:

Divide data into fixed-size blocks.

Add all blocks together using binary addition.

Take the 1’s complement of the result to get the checksum value.

Append this checksum to the transmitted data.

Apply CRC Algorithm:

Choose a generator polynomial (key).

Perform binary division (XOR) between data and the key.

Compute the remainder (CRC bits).

Append these CRC bits to the data before transmission.

Simulate Transmission Over Network:
Introduce random bit errors to simulate an unreliable channel.

Receiver Side – Extract Data:
The receiver separates the data and the error-detecting code (Checksum/CRC bits).

Error Detection:

Checksum: Add received blocks including checksum — if result = all 1’s → no error.

CRC: Perform binary division again — if remainder = 0 → no error, else error detected.

Error Correction / Notification:
If an error is detected, request retransmission or apply simple correction logic (if possible).

Algorithm - 3
Router and Switch Configuration for Optimized Network Traffic
Design the Network Layout:
Identify the number of devices, routers, and switches required for the home or office setup.

Connect Network Devices:
Physically or virtually connect computers, switches, and routers using Ethernet cables or simulation tools like Cisco Packet Tracer.

Assign IP Addresses:
Provide unique IP addresses to all devices and interfaces to enable proper communication.

Configure Switches:

Enable the switch.

Assign ports to specific VLANs (if used).

Ensure all connected devices can communicate within the same network.

Configure Routers:

Set up interfaces with appropriate IP addresses.

Configure routing protocols (e.g., RIP, OSPF) for data flow between networks.

Set up NAT (Network Address Translation) for internet access.

Optimize Network Traffic:
Use Quality of Service (QoS) settings or access control lists (ACLs) to prioritize important traffic and manage bandwidth.

Test Connectivity:
Use commands like ping or tracert between devices to ensure reliable communication and internet connectivity.

Show Simulated Output:
Display the simulation results (successful packet transmission, routing tables, and connectivity tests) in the network simulator.

Experiment - 4

Algorithm:

1. Start.


2. Identify all the computers (hosts) connected in the network.


3. Assign a unique IP address to each computer.


4. Open the command prompt on a system.


5. Type the command arp -a to view the ARP table.


6. The table displays IP addresses and their corresponding MAC addresses.


7. If the ARP table is empty, send a ping command to another system (e.g., ping <IP address>).


8. The ARP request is broadcasted to find the MAC address for that IP.


9. The destination host replies with its MAC address (ARP reply).


10. The sender updates its ARP table with the new mapping.


11. Verify that the IP and MAC mapping is correctly listed using arp -a.


12. Stop.



Experiment - 5

Algorithm (for Distance Vector Routing):

1. Start.


2. Initialize the distance table for each node with known direct link costs.


3. Set the distance to itself as 0 and others as ∞ (infinity).


4. Each node sends its distance vector to directly connected neighbors.


5. Upon receiving distance vectors from neighbors, update the routing table:

For each destination,

Calculate: New Distance = Cost to Neighbor + Neighbor’s Distance to Destination.

If the new distance is smaller, update the route.


6. Repeat the process until no more updates occur (stable state).


7. Display the final shortest paths.


8. Stop.


Experiment - 6

Algorithm: Real-Time Chat Application using TCP and UDP

1. Start.


2. Create sockets for both TCP (reliable) and UDP (fast) communication.


3. For TCP, the server binds the socket to an IP address and port, then listens for client connections.


4. The client connects to the server using the same IP and port number.


5. Once connected, both TCP sockets exchange messages reliably and in order.


6. For UDP, messages are sent directly to the receiver’s IP and port without establishing a connection.


7. The receiver listens for incoming UDP packets, which may arrive faster but can be lost or unordered.


8. After communication, close both TCP and UDP sockets and stop.