package com.example.controller;

import java.lang.ProcessBuilder.Redirect;
import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.examlpe.model.Department;
import com.examlpe.model.Employee;
import com.example.repository.DepartmentDAO;
import com.example.repository.EmployeeDAO;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

  public final EmployeeDAO employeeDao;
  public final DepartmentDAO departmentDao;

  public EmployeeController(EmployeeDAO EmployeeDao, DepartmentDAO departmentDao) {

    this.employeeDao = EmployeeDao;
    this.departmentDao = departmentDao;

  }

  @GetMapping("/add")
  public String addEmployeeFrom(Model model) throws SQLException {

    List<Department> departments = departmentDao.getDepartments();
    System.out.println("Department count:" + departments.size());
    for (Department dept : departments) {

      System.out.println(dept.getId() + "-" + dept.getName());
    }

    model.addAttribute("departments", departments);
    return "/add";

  }

  @PostMapping("/add")
  public String addEmployee(@RequestParam("name") String name,
      @RequestParam("dob") String dob,
      @RequestParam("position") String position,
      @RequestParam("departmentId") int departmentId,
      Model model) throws ClassNotFoundException, SQLException {

    Employee employee = new Employee();
    employee.setName(name);
    employee.setDob(dob);
    employee.setPosition(position);
    //employee.setDepartment(department);
    employee.setDepartmentId(departmentId);
    EmployeeDAO.addEmployee(employee);

    return "redirect:/employees/list";
  }

  @GetMapping("/list")
  public String list(Model model) throws ClassNotFoundException, SQLException {
    List<Employee> employees = employeeDao.getAllDepartments();

    model.addAttribute("employees", employees);
    return "/list";
  }
  
  @GetMapping("/edit")
  public String updateShowForm(@RequestParam("id") int id, Model model) throws ClassNotFoundException, SQLException {
  	Employee employee = employeeDao.getByEmployeeId(id);
  	model.addAttribute("employee", employee);
  	model.addAttribute("departments", departmentDao.getDepartments());
  	return "/edit";
  }
  
  @PostMapping("/edit")
  public String edit(
  		@RequestParam("id") int id,
  		@RequestParam("name") String name,
  		@RequestParam("dob") String dob,
  		@RequestParam("position") String position,
  		@RequestParam(value = "departmentId", required = false) Integer departmentId,
  		Model model) {

  	Employee emp = new Employee();
  	emp.setId(id);
  	emp.setName(name.trim());
  	emp.setDob(dob);
  	emp.setPosition(position.trim());
  	emp.setDepartmentId(departmentId != null ? departmentId : 0);

  	try {
  		boolean result = employeeDao.updateEmployee(emp);
  		if (result) {
  			System.out.println("Update successful...");
  		} else {
  			System.out.println("Update failed: Employee ID not found");
  		}
  	} catch (SQLException e) {
  		e.printStackTrace();
  	}

  	return "redirect:/employees/list";
  }  
}