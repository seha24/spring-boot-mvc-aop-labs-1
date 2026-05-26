package com.seha.mvcaop.controller;

import com.seha.mvcaop.entity.Employee;
import com.seha.mvcaop.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    //constructor injection
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    //endpoint: /list
    @GetMapping("/list")
    public String listEmployees(Model model){

        //get employees from db
        List<Employee> employeesList = employeeService.findAll();
        //  System.out.println(employeesList);

        //added it to the model
        model.addAttribute("aN_employeesList", employeesList);

        return "employees/list-employees";
    }

    //endpoint: /showFormForAdd
    @GetMapping("/showFormForAdd")
    public String showFormForAdd(Model model){

        //create model attribute to bind Form data
        model.addAttribute("aN_employee", new Employee());

        return "employees/employee-form";
    }

    @GetMapping("/showFormForUpdate")
    public String showFormForUpdate(@RequestParam("employeeId") int idReceived, Model model){
        //get the employee saved in the db by id
        Employee employee1 = employeeService.findById(idReceived);

        //create model attribute to bind Form data to populate it
        model.addAttribute("aN_employee", employee1);

        //send the model to the view
        return "employees/employee-form";
    }

    //endpoint: /save   [Post]
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("aN_employee") Employee anEmployee){

        //save employee
        //System.out.println(anEmployee);
        employeeService.save(anEmployee);

        return "redirect:/employees/list";
    }

    //endpoint: /delete     [Get]
    @GetMapping("/delete")
    public String deleteEmployee(@RequestParam("employeeId") int idReceived) {

        employeeService.deleteById(idReceived);

        //redirect to employees/list endpoint
        return "redirect:/employees/list";
    }

}
