package com.employee_management_sysytem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public void addEmployee(Employee employee) {
      employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(int id){
       Optional<Employee>employeeOptional= employeeRepository.findById(id);
       return employeeOptional.orElse(null);
    }

    public void updateEmployee(int id, Employee updateEmployee){
        Optional<Employee>employeeOptional=employeeRepository.findById(id);
        if(employeeOptional.isPresent()){
            Employee employee=employeeOptional.get();
            employee.setDepartment(updateEmployee.getDepartment());
            employee.setName(updateEmployee.getName());
            employee.setSalary(updateEmployee.getSalary());

            employeeRepository.save(employee);
        }
        else{
            System.out.println("Could not find employee ");
        }

    }

    public  void deleteEmployee(int id){
        employeeRepository.deleteById(id);
    }

    public List<Employee>getEmployeesByDepartment(String department){
        return employeeRepository.findByDepartment(department);
    }
    public void incrementSalary(int id,int percentage){
        Optional<Employee>employeeOptional=employeeRepository.findById(id);
        if(employeeOptional.isPresent()){
            Employee employee=employeeOptional.get();
            double currentSalary=employee.getSalary();
            double increment=currentSalary*percentage/100;
            employee.setSalary(currentSalary+increment);

            employeeRepository.save(employee);
        }
        else {
            System.out.println("Could not find employee ");
        }

    }
}
