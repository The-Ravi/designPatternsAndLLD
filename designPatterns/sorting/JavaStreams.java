package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JavaStreams {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,30,50,50,33,36,33,22,36);

        //sum of even numbers
        list.stream().filter(e -> e%2 ==0).reduce(0,(a,b) -> a+b);
       Double d =  list.stream().map(e -> e *e).filter(e -> e > 15).mapToInt(e -> e).average().getAsDouble();
       System.out.println(d);
       list.stream().map(e -> e*e).filter(e -> e >15).mapToInt(e -> e).average().getAsDouble();

        List<Integer> ans = list.stream().filter(e -> e %2 == 0).collect(Collectors.toList());

        List<Integer> ans1 = list.stream().map(String :: valueOf).filter(e -> e.startsWith("2")).map(Integer :: valueOf).collect(Collectors.toList());
        list.stream().map(String :: valueOf).filter(e -> e.startsWith("2")).map(Integer :: valueOf).collect(Collectors.toList());
        //filter the duplicate elements
        Set<Integer> dup = list.stream().filter(e -> Collections.frequency(list, e) > 1).collect(Collectors.toSet());
        Set<Integer> dupl = list.stream().filter(e -> Collections.frequency(list, e)>1).collect((Collectors.toSet()));

        // max and min values 

        int max = list.stream().max(Comparator.comparing(Integer :: valueOf)).get();

        int mx = list.stream().max(Comparator.comparing(Integer :: valueOf)).get();
        int mn = list.stream().min(Comparator.comparing(Integer :: valueOf)).get();

        int min = list.stream().min(Comparator.comparing(Integer :: valueOf)).get();

        List<Integer> ans2 = list.stream().sorted().collect(Collectors.toList());

        List<Integer> l = list.stream().limit(5).collect(Collectors.toList());

        //skip
        List<Integer> l1 =  list.stream().skip(5).collect(Collectors.toList());

        int sum = l.stream().reduce((p,q) -> p + q).get();
        // System.out.println("sum -> "+ sum);

        //second highest number
        int secondHighest = list.stream().sorted(Collections.reverseOrder()).distinct().skip(1).findFirst().get();

        System.out.println("secondHighest " + secondHighest);

        //second Lowest number
        int secondLowest = list.stream().sorted().distinct().skip(1).findFirst().get();

        System.out.println("secondLowest -> "+ secondLowest);

        list.stream().map(e -> e *e).filter(e -> e >15).mapToInt(e ->e).average().getAsDouble();

        list.stream().map(String :: valueOf).filter(e -> e.startsWith("2")).map(Integer :: valueOf).collect(Collectors.toList());

        list.stream().map(String :: valueOf).filter(e -> e.startsWith("2")).map(Integer :: valueOf).collect(Collectors.toList());
        list.stream().filter(e -> Collections.frequency(list,e) > 1).collect(Collectors.toList());
        list.stream().filter(e -> Collections.frequency(list, e)> 1).collect(Collectors.toList());

        list.stream().max(Comparator.comparing(Integer :: valueOf)).get();
        list.stream().min(Comparator.comparing(Integer :: valueOf)).get();
        list.stream().sorted().collect(Collectors.toList());
        list.stream().limit(5).collect(Collectors.toList());
        list.stream().skip(5).collect(Collectors.toList());
        list.stream().reduce((p,q )-> p + q).get();
        list.stream().sorted(Collections.reverseOrder()).distinct().skip(1).findFirst().get();
        list.stream().map(String :: valueOf).filter(e -> e.startsWith("2")).map(Integer :: valueOf).collect(Collectors.toList());


       // list.stream().map(String :: valueof).filter(e -> e.startsWith("2")).map(Integer :: valueOf).collect(Collectors.toList());
        list.stream().filter(e -> Collections.frequency(l, e) >1).collect(Collectors.toList());
        list.stream().filter(e -> Collections.frequency(l, e) >1).collect(Collectors.toList());

        list.stream().max(Comparator.comparing(Integer :: valueOf)).get();
        list.stream().max(Comparator.comparing(Integer :: valueOf)).get();
        list.stream().max(Comparator.comparing(Integer :: valueOf)).get();

        list.stream().filter(e  -> Collections.frequency(l, e) >1).collect(Collectors.toList());

        HashMap<Integer, Pair> map = new HashMap<>();

        map.put(1,new Pair(23, "t"));
        map.put(2, new Pair(24, "f"));

        for(Map.Entry<Integer, Pair> element: map.entrySet()){
            element.getKey();
            element.getValue();
        }

        map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId))).collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,(e1,e2) -> e1, LinkedHashMap :: new));

        
        LinkedHashMap<Integer, Pair> lmap = map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId)))
        .collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,(e1, e2) -> e1, LinkedHashMap :: new));

        LinkedHashMap<Integer,Pair> nmap = map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair:: getId))).collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,(e,e1) -> e1, LinkedHashMap ::new));

        LinkedHashMap <Integer, Pair> smap = map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId)))
        .collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,(e1,e2) -> e1,LinkedHashMap ::  new));


        LinkedHashMap <Integer, Pair> mapp = map.entrySet().stream()
        .sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId)))
         .collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,(e1, e2) -> e1, LinkedHashMap :: new));


         LinkedHashMap <Integer, Pair> maw = map.entrySet().stream()
         .sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId)))
         .collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue, (e, e1) -> e, LinkedHashMap :: new));
        
         LinkedHashMap<Integer, Pair> jmap = map.entrySet().stream()
         .sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId))).collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue, (e, e1) ->e, LinkedHashMap :: new));


         LinkedHashMap<Integer, Pair> pg = map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId)))
        .collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue, (e, e1) ->e, LinkedHashMap :: new));


         LinkedHashMap<Integer, Pair> map3 = map.entrySet().stream()
         .sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId)))
         .collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue , (e1, e2) -> e1, LinkedHashMap :: new));

         LinkedHashMap<Integer, Pair> msp = map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId)))
         .collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue, (e1, e2)-> e1, LinkedHashMap :: new));

         map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair ::getId))).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry :: getValue,(e1, e) ->e1, LinkedHashMap ::new));

         list.stream().map(String ::valueOf).filter(e -> e.startsWith("2")).map(Integer :: valueOf ).collect(Collectors.toList());
        

        /////////////
        /// 
        map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId))).collect(Collectors.toMap(Map.Entry :: getkey, Map.Entry :: getValue,(e1,e2) -> e1, LinkedHashMap :: new));

         List<String> p = Arrays.asList("apple","nitin","mango");

         Predicate pr = new Predicate<String>() {

            @Override
            public boolean test(String t) {
              
                int i =0;
                int j =t.length()-1;
                while(i <=j){
                    if(t.charAt(i) != t.charAt(j)){
                        return false;
                    }
                    i ++;
                    j --;
                }
                return true;
                
            }
            
         };

         map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Pair :: getId).reversed())).collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue, (old,  nv) -> old, LinkedHashMap :: new));

         List<String> ansl = (List<String>) p.stream().filter(pr).collect(Collectors.toList());

         System.out.println(ansl);
         
        
         // longest string among all strings
        Optional<String> s = p.stream().max((s1,s2) -> Integer.compare(s1.length(), s2.length()));
        s.ifPresent(System.out :: println);

        //person average age
        List<Integer> l2= Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        List<Person> ps = Arrays.asList(new Person("ab","90"), new Person("bc", "30"), new Person("cd", "40"));

        //list to map 

        ps.stream().collect(Collectors.toMap(Person :: getName , Person :: getAge));

        // double ans = ps.stream().mapToInt(Person::getAge).average().orElse(0);

         Map<String, Long> mp  =ps.stream().collect(Collectors.groupingBy(Person ::getAge, Collectors.counting()));

         ps.stream().mapToInt(e -> Integer.parseInt(e.getAge())).average().orElse(0.0);
         ps.stream().mapToInt(e -> Integer.parseInt(e.getAge())).average().orElse(0.0);

         //avearage age of employee
         ps.stream().mapToInt(e -> Integer.parseInt(e.getAge())).average().orElse(0.0);


        String sentence ="hello world hello world hello world";

        Arrays.stream(sentence.split(" ")).collect(Collectors.groupingBy(w -> w, Collectors.counting()));

        ps.stream().sorted(Comparator.comparing(Person :: getName).thenComparing(Person :: getAge)).collect(Collectors.toList());

        list.stream().filter(e -> !list.contains(e)).collect(Collectors.toList());

        //average age

        ps.stream().mapToInt(e -> Integer.parseInt(e.getAge())).average().orElse(0.0);
        
        // double avg = es.stream().mapToInt(e ->Integer.parseInt(e.getSalary())).average.orElse(0.0);

       // Two unsorted arrays
       Integer[] array1 = {5, 3, 8, 1};
       Integer[] array2 = {7, 2, 4, 6};

       Stream.concat(Arrays.stream(array1), Arrays.stream(array2)).sorted().collect(Collectors.toList());

       //most frequent elements
       List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");

        String a = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
       .entrySet().stream().max(Map.Entry.comparingByValue())
       .get().getKey();


       
      String sr = "my name name is is Ravi";

      Map<String, Long> mapq = Arrays.stream(sr.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

       

       System.out.println(mapq);


        
    }

    // source //intermediate //terminal


   

}