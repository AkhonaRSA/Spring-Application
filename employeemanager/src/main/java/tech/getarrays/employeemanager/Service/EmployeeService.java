package tech.getarrays.employeemanager.Service;

import jakarta.transaction.Transactional;
import jdk.jfr.Threshold;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tech.getarrays.employeemanager.Repository.EmployeeRepo;
import tech.getarrays.employeemanager.exception.UserNotFoundException;
import tech.getarrays.employeemanager.model.Employee;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class EmployeeService {
    private final EmployeeRepo employeeRepoo;
   @Autowired
    public EmployeeService(EmployeeRepo employeeRepoo) {
        this.employeeRepoo = employeeRepoo;
    }

    //create a method to add and employee
    public Employee addEmployee(Employee employee){
       employee.setEmployeeCode(UUID.randomUUID().toString());
       return employeeRepoo.save(employee);
    }

    public List<Employee> findAllEmployees(){
       return employeeRepoo.findAll();
    }

    public Employee updateEmployee(Employee employee){
       return employeeRepoo.save(employee);
    }

    public Employee findEmployeeById(Long id) {
        return employeeRepoo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    public void deleteEmployee(Long id){
       employeeRepoo.deleteEmpById(id);
    }

}
