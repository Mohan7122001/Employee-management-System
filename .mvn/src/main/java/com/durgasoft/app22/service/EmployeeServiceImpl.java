package com.durgasoft.app22.service;

import com.durgasoft.app22.beans.Employee;
import com.durgasoft.app22.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    private EmployeeRepository employeeRepository;

    @Transactional
    @Override
    public String addEmployee(Employee employee) {

        String status="";
        Employee emp=employeeRepository.save(employee);
        if(emp.getEno()==employee.getEno()){
            status="success";
        }
        else{
            status="Failure";
        }
        return status;
    }

    @Override
    public Employee searchEmployee(int eno) {
        Employee employee=employeeRepository.findEmployeeByEno(eno);
        return employee;
    }

    @Transactional
    @Override
    public int updateEmployee( Employee employee) {
        String status="";
        int rowCount=employeeRepository.updateEmployeeByEno(
                employee.getEno(),
                employee.getEname(),
                employee.getEsal(),
                employee.getEaddr()
        );
        return rowCount;
    }

    @Transactional
    @Override
    public String deleteEmployee(int eno) {
        employeeRepository.deleteEmployeeByEno(eno);
        return "success";
    }
}
