package facadeDesignPattern;

import java.security.Provider.Service;

public class Main {
    public static void main(String[] args) {
        HomeAutomate a = new HomeAutomate();
        a.activateHomeAutomate();
    }
    //provide a simple interface in between complex subsystems.
    // It hides the complexities of the system and provides an interface to the client using which the client can access the system.

    /*          Client
                |
                v
          +-------------+
          | OrderFacade |
          +-------------+
           /     |      \
          /      |       \
         v       v        v
    Payment   Inventory  Notification
    Service    Service     Service  */   
}
