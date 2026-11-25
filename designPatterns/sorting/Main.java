package sorting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) throws Exception {
        
        // BubbleSort b = (String s) ->{
        //     System.out.println("bird is " + s);
        // };
        // b.sort("eagle");

        List<Pair> list = new ArrayList<>();
        list.add(new Pair(0, "ada"));
        list.add(new Pair(2, "dbc"));

        list.sort(Comparator.comparing(Pair :: getName).thenComparing(Comparator.comparingInt(Pair :: getId)).reversed());

        list.sort((a,b) -> a.getName().compareTo(b.getName()));


        list.sort((a,b) -> a.getName().compareTo(b.getName()));
        list.sort(Comparator.comparing(Pair :: getId));
        list.sort((a,b) -> Integer.compare(a.getId(), b.getId()) );
        Collections.sort(list, new Client());
        System.out.println(list.toString());

        new Thread(() ->{
            try {
                for(int i = 0 ; i < 5; i++){
                    System.out.println("i" + i);
                }
            } catch (Exception e) {
               e.printStackTrace();
            }
        }).start();

        Optional<String> s = Optional.of("hello");

        if(s.isPresent()){

        }else{

        }

        Optional<String> emOptional = Optional.empty();
        String val = emOptional.orElse("Default value");

        // serialization
        Person p  = new Person("Ravi", "27");

        try(FileOutputStream fo = new FileOutputStream("person.txt");
        ObjectOutputStream out  = new ObjectOutputStream(fo)){
            out.writeObject(p);
            System.out.println("object serialized successfully");
        }


        // Deserialization

        Person p1 = null;

        try(FileInputStream fi = new FileInputStream("pp");
        ObjectInputStream oi = new ObjectInputStream(fi)){

            p1 = (Person)oi.readObject();
            System.out.println(p1.getName());
        }

        //serialization
        try(FileOutputStream fo = new FileOutputStream("tab.tx");
        ObjectOutputStream obj = new ObjectOutputStream(fo)){
        obj.writeObject(obj);
        }

        Person p2= null;
        
        //deserialization
        try(FileInputStream fi = new FileInputStream("pa");
        ObjectInputStream of = new ObjectInputStream(fi)){
            p2 = (Person)of.readObject();
            System.out.println(p2.getName());
        }




        Person p3  = new Person("Ravi", "27");

        try(FileOutputStream fo = new FileOutputStream("p.txt");
        ObjectOutputStream ob = new ObjectOutputStream(fo)){
            ob.writeObject(fo);
        }


        Person p4 = null;

        try(FileInputStream fi = new FileInputStream("sfdf");
        ObjectInputStream oi = new ObjectInputStream(fi)){
            p4 = (Person)oi.readObject();
            System.out.println(p4.getName());
        }

        //serialization

        try(FileOutputStream fo = new FileOutputStream("sdf.txt");
        ObjectOutputStream ob = new ObjectOutputStream(fo)){
            ob.writeObject(fo);
        }


        //deserializtion
        Person p8 = null;

        try(FileInputStream fi = new FileInputStream("sfedd");
        ObjectInputStream oi = new ObjectInputStream(fi)){
            p8 =(Person)oi.readObject();
        }

        Person pe = new Person("val", "l");

        try(FileOutputStream fi =  new FileOutputStream("null.txt");
        ObjectOutputStream os = new ObjectOutputStream(fi)){
            os.writeObject(pe);
        }

        Person p0 = null;
        try(FileInputStream fi = new FileInputStream("sdf");
        ObjectInputStream oi = new ObjectInputStream(fi)){
            p0=(Person)oi.readObject();
        }
    }

   


    
   
}
        

