package sorting;

import java.util.Comparator;

public class Client implements Comparator<Pair>{
    
   public int compare(Pair p1, Pair p2){

        return p1.getId() - p2.getId();
   }

}
