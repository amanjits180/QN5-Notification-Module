public class Main {

    public static void main(String[] args) {

        GatewayConfig config1 = GatewayConfig.getInstance();
        GatewayConfig config2 = GatewayConfig.getInstance();

        System.out.println("Gateway Name: " + config1.getGatewayName());

        if (config1 == config2) {
            System.out.println("Singleton works! Only one instance exists.");
        } else {
            System.out.println("Singleton failed!");
        }
    }
}