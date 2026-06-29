package com.durgasoft.app22.repository;


import com.durgasoft.app22.beans.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ModelAttribute;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    Employee findEmployeeByEno(int eno);

    @Transactional
    @Modifying
    @Query("update Employee set ename=:ename,esal=:esal,eaddr=:eaddr where eno=:eno")
    public int updateEmployeeByEno(int eno,String ename,float esal,String eaddr);

    void deleteEmployeeByEno(int eno);
}
