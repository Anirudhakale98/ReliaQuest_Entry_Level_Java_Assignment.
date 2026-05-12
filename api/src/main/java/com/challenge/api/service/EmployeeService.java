package com.challenge.api.service;

import com.challenge.api.DTO.EmployeeDTO;
import com.challenge.api.model.Employee;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

// Actually here we write the quries to fetech the values from DB,
// but we are not using DB so just defining sample functions.

@Service
public class EmployeeService {
    public List<Employee> getListOfEmployee() {
        // we call DB and return list of employee
        return generateMockEmployees();
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        List<Employee> employees = generateMockEmployees();

        // we call DB to get the employee by uuid, but since we are not using DB, we just filter the mock data to find
        // the employee with the given uuid.

        return employees.stream()
                .filter(emp -> emp.getUuid().equals(uuid))
                .findFirst()
                .orElse(null);
    }

    public Employee createEmployee(Employee requestBody) {
        if (requestBody == null) {
            return null;
        }

        EmployeeDTO employee = new EmployeeDTO();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(requestBody.getFirstName());
        employee.setLastName(requestBody.getLastName());
        employee.setFullName(requestBody.getFullName());
        employee.setEmail(requestBody.getEmail());
        employee.setAge(requestBody.getAge());
        employee.setSalary(requestBody.getSalary());
        employee.setJobTitle(requestBody.getJobTitle());
        employee.setContractHireDate(Instant.now());

        // Here we write DB insert
        // But since we are not using DB, we just return the created employee object with generated UUID and current
        // hire date.

        return employee;
    }

    private List<Employee> generateMockEmployees() {
        List<Employee> employees = new ArrayList<>();

        // this should be from DB but here created mock data to send emplyee.

        EmployeeDTO emp1 = new EmployeeDTO();
        emp1.setUuid(UUID.fromString("550e8400-e29b-41d4-a716-446655440000"));
        emp1.setFirstName("John");
        emp1.setLastName("Doe");
        emp1.setFullName("John Doe");
        emp1.setEmail("john.doe@company.com");
        emp1.setAge(30);
        emp1.setSalary(75000);
        emp1.setJobTitle("Senior Developer");
        emp1.setContractHireDate(Instant.parse("2020-01-15T10:00:00Z"));
        employees.add(emp1);

        EmployeeDTO emp2 = new EmployeeDTO();
        emp2.setUuid(UUID.fromString("550e8400-e29b-41d4-a716-446655440001"));
        emp2.setFirstName("Jane");
        emp2.setLastName("Smith");
        emp2.setFullName("Jane Smith");
        emp2.setEmail("jane.smith@company.com");
        emp2.setAge(28);
        emp2.setSalary(70000);
        emp2.setJobTitle("Software Engineer");
        emp2.setContractHireDate(Instant.parse("2019-06-20T09:30:00Z"));
        employees.add(emp2);

        EmployeeDTO emp3 = new EmployeeDTO();
        emp3.setUuid(UUID.fromString("550e8400-e29b-41d4-a716-446655440002"));
        emp3.setFirstName("Bob");
        emp3.setLastName("Johnson");
        emp3.setFullName("Bob Johnson");
        emp3.setEmail("bob.johnson@company.com");
        emp3.setAge(35);
        emp3.setSalary(85000);
        emp3.setJobTitle("Technical Lead");
        emp3.setContractHireDate(Instant.parse("2018-03-10T08:00:00Z"));
        employees.add(emp3);

        return employees;
    }
}
