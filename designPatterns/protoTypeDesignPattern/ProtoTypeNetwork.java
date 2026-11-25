package protoTypeDesignPattern;

public class ProtoTypeNetwork implements Cloneable{
    private String networkName;
    private String networkIp;

    public ProtoTypeNetwork(String networkName, String networkIp) {
        this.networkName = networkName;
        this.networkIp = networkIp;
    }

    public String getNetworkName() {
        return networkName;
    }

    public void setNetworkIp(String networkIp) {
        this.networkIp = networkIp;
    }

    public String getNetworkIp() {
        return networkIp;
    }

    public void loadImportantData() throws InterruptedException {
        // Simulate loading important data from the network
        System.out.println("Loading important data from network: " + networkName);
        Thread.sleep(50);
    }

    public String toString() {
        return ("Network Name: " + networkName + ", Network IP: " + networkIp);
    }

    public Object clone() throws CloneNotSupportedException {
        return  super.clone();
    }
    
}
