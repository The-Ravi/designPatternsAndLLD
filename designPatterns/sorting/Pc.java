package sorting;

public class Pc {
    int i;
    boolean flag = false;
    public static void main(String[] args) {
        
        Pc obj = new Pc();
        
        Thread prod = new Thread(new Runnable() {
            @Override
            public void run() {
                int i = 0;
                while(true){
                    obj.set(i++);
                }
                
            }
        });

        Thread con = new Thread(new Runnable() {
            @Override
            public void run() {
                while(true){
                    obj.get();
                }
               
            }
        });

        prod.start();
        con.start();
    }
    
    public  synchronized void set(int i){
            while(flag){
                try {
                    wait();
                } catch (Exception e) {
                    // TODO: handle exception
                }
            }
            flag = true;
            this.i = i;
            notify();
    }

    public synchronized void get(){
            while(!flag){
                try {
                    wait();
                } catch (Exception e) {
                    // TODO: handle exception
                }
            }
            flag =false;
            notify();
    }


}
