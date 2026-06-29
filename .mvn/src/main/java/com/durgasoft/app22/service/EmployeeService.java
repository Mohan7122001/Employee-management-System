package com.durgasoft.app22.service;

import com.durgasoft.app22.beans.Employee;
import org.springframework.jdbc.core.SqlReturnType;
import org.springframework.web.bind.annotation.ModelAttribute;


public interface EmployeeService {
    public String addEmployee(Employee employee);
    public Employee searchEmployee(int eno);
    public int updateEmployee(Employee employee);
    public String deleteEmployee(int eno);
}
