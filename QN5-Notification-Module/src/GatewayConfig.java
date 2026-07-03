public final class GatewayConfig {

    private static GatewayConfig instance;

    private String gatewayName;

    private GatewayConfig() {
        gatewayName = "PesaLink Gateway";
    }

    public static GatewayConfig getInstance() {
        if (instance == null) {
            instance = new GatewayConfig();
        }
        return instance;
    }

    public String getGatewayName() {
        return gatewayName;
    }

    public void setGatewayName(String gatewayName) {
        this.gatewayName = gatewayName;
    }
}