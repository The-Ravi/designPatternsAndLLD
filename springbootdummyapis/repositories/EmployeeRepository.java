package springbootdummyapis.repositories;

import java.util.concurrent.ConcurrentHashMap;

@Repository
public class EmployeeRepository {

        private final Map<Long, Employee> map = new ConcurrentHashMap<>();

        public Employee save(Employee emp){
            emp.put(emp.id(), emp);
            return emp;
        }

        public Optional<Employee> findById(Long id){
            return Optional.ofNullable(map.get(id));
        }


        public List<Employee> findAllEmployee(){
           return ArrayList<>(map.values());
        }

        public boolean existById(Long id){
            return map.containsKey(id);
        }

        public void deleteById(Long id){
            map.remove(id);
        }



}
