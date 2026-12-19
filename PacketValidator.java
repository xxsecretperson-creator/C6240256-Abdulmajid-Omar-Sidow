public class PacketValidator {

    public static boolean isValidIP(String ip) {
        String[] parts = ip.split("\\.", -1);
        if (parts.length != 4) {
            return false;
        }
        for (int i = 0; i < parts.length; i++) {
            try {
                int number = Integer.parseInt(parts[i]);
                if (number < 0 || number > 255) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidProtocol(String protocol) {
        return protocol.equalsIgnoreCase("TCP")
                || protocol.equalsIgnoreCase("UDP")
                || protocol.equalsIgnoreCase("ICMP");
    }
}
