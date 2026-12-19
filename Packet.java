public class Packet {

    private static int counter = 100;

    private String id;
    private String sourceIP;
    private String destinationIP;
    private String protocol;

    public Packet(String sourceIP, String destinationIP, String protocol) {
        counter++;
        this.id = "P" + counter;
        this.sourceIP = sourceIP;
        this.destinationIP = destinationIP;
        this.protocol = protocol.toUpperCase();
    }

    public static void resetCounter() {
        counter = 100;
    }

    public String getId() {
        return id;
    }

    public String getSourceIP() {
        return sourceIP;
    }

    public String getDestinationIP() {
        return destinationIP;
    }

    public String getProtocol() {
        return protocol;
    }

    public String toString() {
        return id + " | " + sourceIP + " | " + destinationIP + " | " + protocol;
    }
}
