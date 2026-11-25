package sorting;

public class PC1 {
    int i ;
    boolean flag ;

    public static void main(String[] args) {
        PC1 obj = new PC1();
        Thread prod = new Thread(new Runnable(){

            @Override
            public void run() {
               int i =0;
               while (true){
                obj.set(i++);
               }
            }
            
        });

        Thread con = new Thread(new Runnable(){

            @Override
            public void run() {
               while (true){
                obj.get();
               }
            }
            
        });
        prod.start();
        con.start();
    }

    public synchronized void set(int i){
        while(flag){
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
        }
        this.i =i;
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
