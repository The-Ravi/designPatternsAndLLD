package sorting;

public class Stream {
    
/*
 // to find the department with the name of person with highest salary
 
    list.stream()
    .collect(Collectors.groupingBy(
        Employee::getDepartment,
        Collectors.collectingAndThen(
            Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
            e -> e.map(Employee::getName).orElse(null)
        )
    ));

    // to find the duplicates in an array 

    List<Integer> duplicates = Arrays.stream(arr)
            .boxed() // Convert int to Integer
            .collect(Collectors.groupingBy(e -> e, Collectors.counting()))
            .entrySet().stream()
            .filter(entry -> entry.getValue() > 1) // Find elements occurring more than once
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());

            Arrays.stream(arr).boxed().collect(Collectors.groupingBy(e ->e, Collectors.counting()).entrySet().filter(e -> e.getValue()>1).map(Map.Entry :: getKey).collect(Collectors.toList()))


            //3rd highest number in a list
            int a = list.stream().sorted(Comparator.comparing(Integer :: valueOf).reversed()).skip(3).findFirst();

            // to find the duplicates in a list
            Set<Integer> set = list.stream().filter(e -> Collections.frequency(list, e )> 1).collect(Collectors.toSet())

            // find number starting with 2 in a list of integers
            list.stream().map(String :: valueOf).filter(e -> e.startsWith("2")).map(Integer :: valueOf).collect(Collectors.toList());

            list.stream().sorted(Collections.reverseOrder()).distinct().skipt(2).findFirst();

            
            map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparingInt(Employee :: getAge))).collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue, (e, e1) -> e, LinkedHashMap :: new));

            Predicate<String> p = new Predicate<String>(){

                public boolean test(String s){
                    int i =0, int j = 
                }
                
            
            };
*/
    

}
