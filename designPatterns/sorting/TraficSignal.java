package sorting;

public class TraficSignal {
    public static void main(String[] args) {
        
        String [] signals ={"RED","YELLOW","GREEN"};

        Thread t = new Thread(new Runnable() {
            
            @Override
            public void run() {
                int currentSignal = 0;
                while (true) {
                    
                    switch (signals[currentSignal]) {
                        case "RED":
                           System.out.println("Red signal");
                            try {
                                Thread.sleep(5000);
                            } catch (InterruptedException e) {
                                // TODO Auto-generated catch block
                                e.printStackTrace();
                            } 
                            break;
                        case "YELLOW":
                          System.out.println("Yellow Signal");
                            try {
                                Thread.sleep(5000);
                            } catch (InterruptedException e) {
                                // TODO Auto-generated catch block
                                e.printStackTrace();
                            }
                            break;

                        case "GREEN":
                            System.out.println("Green Signal");
                              try {
                                  Thread.sleep(5000);
                              } catch (InterruptedException e) {
                                  // TODO Auto-generated catch block
                                  e.printStackTrace();
                              }
                              break;
                    }

                    currentSignal = (currentSignal + 1 ) % signals.length;

                }   
            }
        });

        t.start();

    }
}
