package sorting;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main1 {
    
   public static void main(String [] args){

        List<Random> al = new ArrayList<>();
        al.add(new Random(1, "name"));

        //Collections.sort(al);
        Collections.sort(al, new Comparator<Random>() {

            @Override
            public int compare(Random o1, Random o2) {
               return o1.getName().compareTo(o2.getName());
            }
            
        });

        Collections.sort(al, new Comparator<Random>() {
         public int compare(Random r1, Random r2){
            return r1.getName().compareTo(r2.getName());
         }
        });
        

        

   }
   

}
