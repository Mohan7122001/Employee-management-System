package com.durgasoft.app22.controller;

import com.durgasoft.app22.beans.Employee;
import com.durgasoft.app22.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @RequestMapping("/home")
    public String showHomePage(){
        return "home";
    }

    @RequestMapping(value = "/addform",method = RequestMethod.GET)
    public String showAddForm(Model model){
        model.addAttribute("employee","new Employee()");
        return "addform";
    }

    @RequestMapping(value = "/searchform",method = RequestMethod.GET)
    public String showSearchForm(Model model){
        return "searchform";
    }

    @RequestMapping(value = "/updateform", method = RequestMethod.GET)
    public String showUpdateForm(Model model){
        model.addAttribute("employee",new Employee());
        return "updateform";
    }

    @RequestMapping(value = "/editform",method = RequestMethod.POST)
    public String showEditForm(@RequestParam("eno") int eno,Model model){
        Employee employee=employeeService.searchEmployee(eno);
        if(employee==null){
            model.addAttribute("statusMessage","Employee Not Found");
            return "status";
        }
        else{
            model.addAttribute("employee", employee);
            return "editform";
        }
    }

    @RequestMapping(value = "/deleteform",method = RequestMethod.GET)
    public String showDeleteForm(Model model){
        return "deleteform";

    }

    @RequestMapping(value = "/add",method = RequestMethod.POST)
    public String addEmployee(@ModelAttribute Employee employee, Model model) {

        Employee emp = employeeService.searchEmployee(employee.getEno());

        if (emp == null) {
            String status = employeeService.addEmployee(employee);


            if (status.equalsIgnoreCase("success")) {
                model.addAttribute("statusMessage", "Employee Added Successfully");
            }
            if (status.equalsIgnoreCase("failure")) {
                model.addAttribute("statusMessage", "Employee Insertion Failed");
            }
        }
        else {
            model.addAttribute("statusMessage", "Employee Already Existed");
        }
        return "status";
    }
    @RequestMapping(value = "/search",method = RequestMethod.POST)
    public String searchEmployee(@RequestParam("eno") int eno, Model model){

        Employee employee=employeeService.searchEmployee(eno);
        if(employee==null){
            model.addAttribute("statusMessage","Employee Not Found");
            return "status";
        }
        else{
            model.addAttribute("employee",employee);
            return "empDetails";
        }

    }

    @RequestMapping(value = "/update",method = RequestMethod.POST)
    public String updateEmployee(@ModelAttribute Employee employee,Model model){


        int rowCount=employeeService.updateEmployee( employee);
        if(rowCount==1){
           model.addAttribute("statusMessage","Employee updated Successfully");
        }
        else {
            model.addAttribute("statusMessage","Employee Updated Failed");
        }
        return "status";
    }

   @RequestMapping(value = "/delete",method = RequestMethod.POST)
    public  String deleteEmployee(int eno,Model model){
        Employee employee=employeeService.searchEmployee(eno);
        if(employee==null){
            model.addAttribute("statusMessage","Employee Not Found");
        }
        else {
            String status=employeeService.deleteEmployee(eno);
            if(status.equalsIgnoreCase("success")){
                model.addAttribute("statusMessage","Employee Deleted Successfully");
            }
            else {
                model.addAttribute("statusMessage","Employee Deleted Failed");
            }
        }
        return "status";
    }
}
