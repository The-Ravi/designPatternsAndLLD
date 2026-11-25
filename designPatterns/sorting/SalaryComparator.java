package sorting;

import java.util.Comparator;

public class SalaryComparator implements Comparator<Employee>{
    
    public int compare(Employee a, Employee b){
        return Double.compare(a.getAge(), b.getAge());
    }
}
