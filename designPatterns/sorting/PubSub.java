package sorting;

public class PubSub {
    int i;
    boolean flag = false;

    public static void main(String[] args) {
        PubSub obj = new PubSub();
        Thread pub = new Thread(new Runnable() {
            @Override
            public void run() {
                int i =0;
                while(true){
                    obj.set(i++);
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                }  
            }
        });

        Thread sub = new Thread(new Runnable() {
            @Override
            public void run() {
                while(true){
                    obj.get();
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                }
                
            }
        });
    }

    public synchronized void set(int i){
        while(flag){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        this.i = i;
        flag = true;
        notify();
    }

    public synchronized void get(){
        while(!flag){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        flag = false;
        notify();
    }
}
