package springbootdummyapis.controllers;

import springbootdummyapis.services.EmployeeService;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeesController {

    public final EmployeeService employeeService;

    public EmployeesController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }


    @GetMapping({"/id"})
    public ResponseEntity<Employee> getEmployee(@PathVariable Long id){

        return new ResponseEntity.ok(employeeService.getById(id));
    }


    @GetMapping
    public ResponseEntity<Employee> getAllEmployees(){

        return new ResponseEntity.ok(employeeService.getAll());
    }


    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee emp){
        Employee createdEmployee = employeeService.createEmployee(emp);

        return new ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }
    

    @PutMapping("{/id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee emp){
        return new ResponseEntity.ok(employeeService.update(id, emp));
    }


    @PatchMapping("{/id")
    public ResponseEntity<Employee> patchEmployee(@PathVariable Long id, @RequestBody Map<String, Object> updates){
        
    }

}
