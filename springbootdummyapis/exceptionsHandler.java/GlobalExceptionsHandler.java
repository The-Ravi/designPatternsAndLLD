package springbootdummyapis.exceptionsHandler.java;

import springbootdummyapis.exceptions.EmployeeNotfoundException;

@RestControllerAdvice
public class GlobalExceptionsHandler {
    
    @ExceptionHandler(EmployeeNotfoundException.claa)
    public ResponseEntity<String> handleNotFound(EmployeeNotfoundException ex){
        return new ResponseEntity.status(HttpStatus.NOTFOUND).body(ex.getMessage());
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericExceptions(Exception ex){
        return new ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("something went wrong");
    }
}
