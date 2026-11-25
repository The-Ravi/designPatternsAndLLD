package sorting;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Employeees {
    private String name;
    private String department;
    private int salary;

    public Employeees (String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getSalary() { return salary; }

    @Override
    public String toString() {
        return "Employee{name='" + name + "', department='" + department + "', salary=" + salary + "}";
    }

    public static void main(String[] args) {
         List<Employeees> employees = Arrays.asList(
            new Employeees("Alice", "HR", 50000),
            new Employeees("Bob", "IT", 60000),
            new Employeees("Charlie", "HR", 55000),
            new Employeees("David", "IT", 70000)
        );

       Employeees ee =  employees.stream().filter(e -> e.getSalary() == 100).findAny().orElse(null);
        // find the avg salary of HR and IT department using stream

      Map<String,Double> um = employees.stream().collect(Collectors.groupingBy(
        Employeees::getDepartment,
        Collectors.averagingDouble(Employeees::getSalary)
       ));

       Map<String, Double> mp= employees.stream().collect(Collectors.groupingBy(Employeees :: getDepartment, Collectors.averagingDouble(Employeees :: getSalary)));


       //employees.stream().filter(e -> e.getDepartment().equalsIgnoreCase("HR")).min(Collectors.groupingBy(Employeees :: getDepartment));

       Map<String, Employeees> m  = employees.stream().filter(e -> e.getSalary() > 55000).collect(Collectors.toMap(Employeees :: getDepartment, Function.identity(),(existing, replacement) -> existing));

        //list to map<Department, Employee> collect employee having salary greater than 55000
       Map<String, List<Employeees>> ma  = employees.stream().filter(e -> e.getSalary() > 55000).collect(Collectors.groupingBy(Employeees :: getDepartment));

        
       //summing double
       Map<String, Double> ms =  employees.stream().collect(Collectors.groupingBy(Employeees :: getDepartment, Collectors.summingDouble(Employeees :: getSalary)));


        // Question: Find the department with the highest total salary.

            Map<String, Integer> mo = employees.stream().collect(Collectors.groupingBy(Employeees :: getDepartment, Collectors.summingInt(Employeees :: getSalary)));
           String d =  mo.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();

           mo.entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();


        // Question: Get a list of employee names whose salary is greater than 60,000.

            List<String> nam = employees.stream().filter(e -> e.getSalary() >= 60000).map(Employeees :: getName).collect(Collectors.toList());

        // Question: Find the highest salary .
        
        int s = employees.stream().max(Comparator.comparingInt(Employeees :: getSalary)).get().salary;

        //list of employees having max salary

        List<Employeees> ef = employees.stream().filter(e -> e.getSalary() == s).collect(Collectors.toList());
      

        // remove duplicate objects using distinct
        List<Employeees> em = employees.stream().distinct().collect(Collectors.toList());

        /*// Group products by category and find the product with the highest price in each category
        Map<String, Product> highestPricedProductByCategory = products.stream()
            .collect(Collectors.groupingBy(
                Product::getCategory, 
                Collectors.collectingAndThen(
                    Collectors.maxBy(Comparator.comparingDouble(Product::getPrice)),
                    optional -> optional.orElse(null) // Optional handling
                )
            )); 
            
            approach 2

            Map<String, Optional<Student>> result = students.stream()
            .collect(Collectors.groupingBy(
                Student::getGrade,
                Collectors.minBy(Comparator.comparingInt(Student::getAge))
            ));
            
            */


            /*
             * // Group by city and find the department with the highest total salary
            Map<String, String> result = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getCity, // Group by city
                Collectors.collectingAndThen(
                    Collectors.groupingBy(
                        Employee::getDepartment, // Group by department within each city
                        Collectors.summingDouble(Employee::getSalary) // Sum salaries in each department
                    ),
                    cityDepartmentMap -> cityDepartmentMap.entrySet().stream()
                        .max(Map.Entry.comparingByValue()) // Find department with max total salary
                        .map(Map.Entry::getKey) // Get the department name
                        .orElse(null) // Handle case where there are no employees
                )
            ));
             */

            /* To find the customer with the highest total order amount:

               list.stream().collect(Collectors.groupingBy(Orders :: getCustomerName, Collectors.summingDouble(Orders :: getOrderAmount))).entrySet)()
               .stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse(null)
             */

             // to find frequency of each character in a string
             String input = "hello world";

             Map<Character, Long> frequencyMap = input.chars()
                 .mapToObj(ch -> (char) ch) // Convert int stream to char stream
                 .filter(Character::isLetterOrDigit) // Filter only letters or digits (optional)
                 .collect(Collectors.groupingBy(
                     Function.identity(), // Group by character
                     Collectors.counting() // Count occurrences
             ));

             input.chars().mapToObj(ch -> (char) ch).filter(Character :: isLetterOrDigit).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

             input.chars().mapToObj(c ->(char)c).filter(Character :: isLetterOrDigit).collect(Collectors.groupingBy(Function.identity() , Collectors.counting()));

         //list of company names containg all depts

        /*  List<String> ans = list.stream().collect(Collectors.groupingBy(Employee :: getcompanyName, Collectors.mapping(Employee :: getDepartment, Collectors.toList())))
            .entrySet().stream().filter(e -> e.getValue().containsAll(deptName)).map(Map.Entry :: getKey).collect(Collectors.toList()); 
        */

        /*
         Write a Stream API query to calculate the net balance for each account by summing all credit transactions and subtracting 
         all debit transactions. Return the result as a Map<String, Double>, where the key is the accountId and the value is the net balance.


         list.stream().collect(Collectors.groupingBy(Transaction :: getAccountId, Collectors.summingDouble(
            transaction -> transaction.getType().equals("credit") ? transaction.getAmount() : - transaction.getAmount()
            )))
         */

         /*
           List<Employee> top3HighestEarners = employees.stream()
            .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()) // Sort by salary in descending order
            .limit(3) // Take the top 3 employees
            .collect(Collectors.toList()); // Collect to a List

            System.out.println(top3HighestEarners);

          */

        /*
          List<String> topEmployees = employees.stream()
            .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()) // Sort by salary in descending order
            .limit(3) // Take the top 3 employees
            .map(employee -> employee.getName() + ": " + employee.getSalary()) // Format as "Name: Salary"
            .collect(Collectors.toList()); // Collect as a list

              System.out.println(topEmployees);
        */

        /*
         List<String> words = Arrays.asList("apple", "banana", "cherry", "date");

            List<Character> uniqueChars = words.stream()
                .flatMap(word -> word.chars().mapToObj(c -> (char) c)) // Flatten words into a stream of characters
                .collect(Collectors.groupingBy(c -> c, Collectors.counting())) // Count frequency of each character
                .entrySet().stream()
                .filter(entry -> entry.getValue() == 1) // Keep only characters that appear once
                .map(Map.Entry::getKey) // Extract the character
                .sorted() // Sort the characters
                .collect(Collectors.toList());

            System.out.println(uniqueChars);

         */

         /*
           String input = "swiss";

            Character firstNonRepeatedChar = input.chars() // Convert String to IntStream of characters
                .mapToObj(ch -> (char) ch) // Convert each int to a Character
                .collect(Collectors.groupingBy(c -> c, Collectors.counting())) // Group characters and count occurrences
                .entrySet().stream() // Stream the entry set
                .filter(entry -> entry.getValue() == 1) // Filter entries with count == 1
                .map(Map.Entry::getKey) // Map to the character (key)
                .findFirst() // Find the first non-repeated character
                .orElse(null); // Return null if no such character exists

            System.out.println(firstNonRepeatedChar);

          */

          /* List<String> topDepartments = emp.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.summingInt(Employee::getSalary)))
            .entrySet()
            .stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .map(Map.Entry::getKey)
            .limit(3)
            .collect(Collectors.toList());

        System.out.println(topDepartments);
        */

        /*
         List<String> words = Arrays.asList("apple", "banana", "grape", "sky");

        long count = words.stream()
                .filter(word -> word.matches(".*[aeiou].*")) // Filter words that contain at least one vowel
                .count(); // Count the filtered words

        System.out.println(count); // Output: 3
         */

        /*
          Map<String, Optional<Employee>> highestSalaryInDept = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
            ));

        // Print the result
        highestSalaryInDept.forEach((department, employee) ->
            employee.ifPresent(e -> System.out.println(department + " = " + e.getName() + ", " + e.getSalary()))
        );
         */

         // name of 3 top employee with highest salary in each department
         /*
         Map<String, List<String>> topEmployeesByDept = list.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment,
            Collectors.collectingAndThen(
                Collectors.toList(),
                empList -> empList.stream()
                    .sorted(Comparator.comparingInt(Employee::getSalary).reversed()) // Sort by salary descending
                    .limit(3) // Get top 3 per department
                    .map(Employee::getName) // Extract names
                    .collect(Collectors.toList()) // Collect into a list
            )
        ));

      

        // highest paying employee name in each department
        /*list.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.collectingAndThen(
                    Collectors.maxBy(Comparator.comparingInt(Employee::getSalary)),
                    optionalEmployee -> optionalEmployee.map(Employee::getName).orElse(null)
                )
            ))
            .entrySet()
            .stream()
            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        */

        //highest average salary
        /*employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)))
            .entrySet()
            .stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse(null);
        */

        // for single person max among all 
       /*
        list.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.collectingAndThen(
                    Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
                    maxEmp -> maxEmp.map(Employee::getName).orElse(null)
                )
            ));

            list.stream().collect(Collectors.groupingBy(Employee :: getDepartment, Collectors.collectingAndThen(
                Collectors.maxBy(Comparator.comparingDouble(Employee :: getSalary)),
                maxoptional -> maxoptional.map(Employee :: getName).orElse(null)
                )))

                {
                    "Electronics" -> Product{id=2, name="Product B", category="Electronics", price=1500},
                    "Furniture" -> Product{id=6, name="Product F", category="Furniture", price=1200}
                }

                products.stream()
                    .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.collectingAndThen(
                            Collectors.maxBy(Comparator.comparingDouble(Product::getPrice)),
                            maxP -> maxP.orElse(null)
                        )
                    ));


            list of highest salary in each department

                list.stream()
                    .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
                    ))
                    .entrySet().stream()
                    .map(entry -> entry.getValue().map(Employee::getSalary).orElse(0.0))
                    .collect(Collectors.toList());

            //minimum slaray in each department using binary operator

              employees.stream()
                .collect(Collectors.toMap(
                    Employeees::getDepartment,
                    Function.identity(), 
                    BinaryOperator.minBy(Comparator.comparingDouble(Employeees::getSalary))
                ));


                //second  highest salary in each department

                list.stream().collect(Collectors.groupingBy(Employee :: getDepartment, Collectors.CollectingAndThen(
                Collectors.toList(),
                empList ->  empList.stream().sorted(Comparator.comparingInt(Employee :: getSalary).reversed()).skip(1).map(Employee :: getName).findFirst() 
                )));

                list.stream().collect(Collectors.groupingBy(Employee :: getSalary)).entrySet().stream().max(Comparator.comparingByKey()).map(Map.Entry :: getvalue).orElse(Collections.emptyList());

        */
      


       //System.out.println(ef);
    }
} 

