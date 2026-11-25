package streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static java.util.stream.Nodes.collect;


public class Streams {
    public static void main(String[] args) {
        //second highest number

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Employee> employees = Arrays.<Employee>asList();
        List<Product> products = Arrays.<Product>asList();

        int x =  list.stream().sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().orElse(null);
        
    
        
        //Group	a	list	of	Employees	by	department,	and	by	department	with	count

        Map<Integer, List<Employee>> maps = employees.stream().collect(Collectors.groupingBy(Employee :: getDept));
        Map<Integer, Long> map = employees.stream().collect(Collectors.groupingBy(Employee :: getDept, Collectors.counting()));

        //Flaten a list

        List<Integer> ans = lists.stream().flatMap(List :: stream).sorted().collect(Collectors.toList());

        //n highest number in a list
        list.stream().sorted(Comparator.comparing(Integer :: valueOf).reversed()).skip(n).findFirst().orElse(null);

        //Frequency count using streams

        String str = "aaabbbcccddeee";

        str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap :: new, Collectors.counting()));

        //Find	duplicates	in	a	list

        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 1, 2, 3);
        Set<Integer> seen = new LinkedHashSet<>();

        list1.stream().filter(i -> !seen.add(i)).distinct().collect(Collectors.toList());

        //Most	valuable	/	max-by-category	
       Map<String, Optional<Product>> maxByCategory	 = products.stream().collect(Collectors.
            groupingBy(Product::getCategory, Collectors.maxBy(Comparator.comparingDouble(Product::getPrice))));

        
        //	Duplicate-detection	across	nested	collections	

        //The goal of this code is to find products that appear in more than one category, 
        // count how many times they appear, and return the duplicate products sorted by name.

        categories.stream().flatMap(cat -> cat.getProducts().stream())
                .collect(Collectors.groupingBy(Product :: getName, Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() >1)           
                .map(Map.Entry :: getKey)
                .sorted(Comparator.thenComparing(Product :: getName))
                .collect(Collectors.toList());
        

        //remove nulls

        list.stream().filter(Objects:: null).collect(Collectors.toList());

        // remove duplicates2
        list.stream().distinct().collect(Collectors.toList());

        //Distinct by a field

        list.stream().collect(Collectors.toMap(Employee :: getName, Function.identity(),(e1,e2 )-> e1)).values();

        //Convert	list	of	employees	to	 Map<Id,	Name> ,	then	handle	the	duplicate-key	crash	

        list.stream().collect(Collectors.toMap(Employee :: getId, Function.identity(),(oldvalue, newValue) -> oldvalue));
        

        //Sort	employees	by	salary,	then	by	name	(multi-field	sort)	

        list.stream().sorted(Comparator.comparingInt(Employee :: getSalary)).thenComparing(Employee :: getName).collect(Collectors.toList());


        //Sum	/	total	using	reduce ,	and	why	reduce	vs	sum()

        list.stream().mapToObject(Employee :: getSalary).reduce(0.0, Double :: sum) ;

        list.stream().mapToDouble(Employee :: getSalary).sum();


        //Find	the	longest	string	using	reduce

        words.stream().reduce((s1, s2) -> s1.length() > s2.length() ? s1 : s2).orElse("");

        //Group	employees	by	department,	but	collect	only	their	names	(not	full	objects)

        Map<String, List<String>> result = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDept,
                        Collectors.mapping(
                                Employee::getName,
                                Collectors.toList()
                        )
                ));
        //	Top-N	per	group	(e.g.,	top	2	highest-paid	employees	per	department)	

        employees.stream().collect(Collectors.groupingBy(Employee :: getDept, 
            Collectors.collectingAndThen(Collectors.toList(), list -> list.stream().sorted(Comparator.comparingDouble(Employee :: getSalary).reversed())
            .limit(2).collect(Collectors.toList()))));
    
       // second highest salary per department

       Map<String, Optional<Employee>> result =
         employees.stream()
        .collect(Collectors.groupingBy(
            Employee::department,
            Collectors.collectingAndThen(
                Collectors.toList(),
                list -> list.stream()
                    .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                    .skip(1)
                    .findFirst()
            )
        ));
       //	Check	if	a	string	is	a	palindrome	/	anagram	using	streams	

       boolean ispalindrome = IntStream.range(0, str.length() /2).allMatch(i -> str.charAt(i) == str.charAt(str.length()- 1 - i));

       //anagram
       boolean isanagram = Arrays.equals(str1.chars().sorted().toArray(), str2.chars().sorted().toArray());

       //	Merge	two	maps	with	the	same	keys	

       Stream.concat(map1.entrySet().stream(), map2.entrySet().stream()).collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue, Integer:: sum));

      //sum of array
      list.stream().mapToInt(Integer::intvalue).sum();

      // Given a HashMap<Integer, Pair>, sort the map by the id field of the Pair object in ascending order using Java Streams,
      //  and return the result as a LinkedHashMap so that the sorted order is preserved.
      map.entrySet().stream().sorted(Comparartor.comparingInt(e -> e.getValue().getId()))
      .collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue, (oldvalue, newValue) -> oldValue, LinkedHashMap :: new));


      //first not repeating character in a string

      String s = "qqeassa";

      Character p = s.chars().mapToObject(c -> (char)c)
        .collect(Collectors.groupingBy(Function.identity()), LinkedHashSet :: new, Collectors.counting())
        .entrySet().stream().filter(e -> e.getValue() > 1).map(Map.Entry :: getKey).findFirst().orElse(null);


        s.chars().mapToObjecct(c -> (char)c).collect(Collectors.groupingBy(Function.identity(), LinkedHashSet :: new, Collectors.counting()))
        .entrySet().stream().filter(e -> e.getValue() >1).map(Map.Entry :: getKey).findFirst().orElse(null);
        







      //  -------------------------------------------------------------------------------------------------------------

      //duplicate characters in a string
        

    }
}
 