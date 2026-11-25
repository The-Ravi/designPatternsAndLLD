package springbootdummyapis.services;

import java.util.List;
import java.util.Map;

import springbootdummyapis.Employee;
import springbootdummyapis.repositories.EmployeeRepository;

@Service
public class EmployeeService {
    
    private EmployeeRepository repository ;

    public EmployeeService(EmployeeRepository repository){
        this.repository = repository;
    }


    public Employee createEmployee(Employee emp){
            if(repository.existById(emp.id())){
                throw new EmployeeAlreadyExistException("id present already :" + emp.id());
            }

            return repository.save(emp);
    }

    public Employee getById(Long id){
          return repository.finById(id).orElseThrow(() -> new EmployeeNotfoundException("Employee not found : ") + id);
    }

    public List<Employee> getAll(){
        return repository.findAllEmployee();
    }

    public Employee update(Long id, Employee emp){
        if(!repository.existById(id)) throw new EmployeeNotFoundException("employee doesnt exist");

        Employee updated = new Employee(id, emp.name(), emp.department(), emp.salary());

        repository.save(updated);
    }

    public Employee patch(Long id, Map<String, Object> updates){

    }

    public void delete(Long id){
         if(!repository.existById(id)) throw new EmployeeNotFoundException("employee doesnt exist");

         repository.deleteById(id);
    }
}
