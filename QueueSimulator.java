public class QueueSimulator {

    private CircularQueue queue = new CircularQueue();

    public void receive(String source, String destination, String protocol) {
        if (!PacketValidator.isValidIP(source)) {
            System.out.println("Invalid source IP");
            return;
        }
        if (!PacketValidator.isValidIP(destination)) {
            System.out.println("Invalid destination IP");
            return;
        }
        if (!PacketValidator.isValidProtocol(protocol)) {
            System.out.println("Invalid protocol, use TCP, UDP or ICMP");
            return;
        }
        Packet packet = new Packet(source, destination, protocol);
        queue.enqueue(packet);
        System.out.println("Enqueued " + packet);
    }

    public void forward() {
        try {
            Packet packet = queue.dequeue();
            System.out.println("Dequeued " + packet);
        } catch (RuntimeException e) {
            System.out.println("Cannot dequeue: " + e.getMessage());
        }
    }

    public void displayAll() {
        queue.displayAll();
    }

    public void printState() {
        System.out.println("size = " + queue.size()
                + ", capacity = " + queue.getCapacity()
                + ", front = " + queue.getFront()
                + ", rear = " + queue.getRear());
    }

    public void runAllStages() {
        queue = new CircularQueue();
        Packet.resetCounter();

        System.out.println();
        System.out.println("STEP 1: Check new queue and dequeue");
        printState();
        forward();

        System.out.println();
        System.out.println("STEP 2: Enqueue P101 to P104");
        receive("192.168.1.10", "192.168.1.20", "TCP");
        receive("192.168.1.11", "192.168.1.21", "UDP");
        receive("192.168.1.12", "192.168.1.22", "ICMP");
        receive("192.168.1.13", "192.168.1.23", "TCP");
        printState();

        System.out.println();
        System.out.println("STEP 3: Dequeue twice");
        forward();
        forward();
        printState();

        System.out.println();
        System.out.println("STEP 4: Enqueue P105 and P106");
        receive("10.0.0.5", "10.0.0.50", "UDP");
        receive("10.0.0.6", "10.0.0.60", "TCP");
        printState();
        displayAll();

        System.out.println();
        System.out.println("STEP 5: Enqueue P107");
        receive("172.16.0.7", "172.16.0.70", "ICMP");
        printState();
        displayAll();

        System.out.println();
        System.out.println("STEP 6: Display all, then dequeue all");
        displayAll();
        while (!queue.isEmpty()) {
            forward();
        }
        printState();

        System.out.println();
        System.out.println("STEP 7: Call expandCapacity()");
        queue.expandCapacity();
        printState();
    }
}
