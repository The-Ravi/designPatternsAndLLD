package protoTypeDesignPattern;

public class NetworkConnection implements Cloneable{
    
   private String ip;

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public void loadImportantData() throws InterruptedException{
        System.out.println("very important data");
        Thread.sleep(2000);
    }
    @Override
    public String toString() {
        return "NetworkConnection [ip=" + ip + "]";
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }



}
