package Controller;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import Entity.Employee;

@Controller
public class EmpController {
	@RequestMapping("/EmpDetails")
	public String empDetails() {
		int id=1;
		String Name="TITU";
		String email="titu@gmail.com";
		long M_No=987654321;
		double Salary=50000.00;
		
		return "Emp_id: "+id+"<br>"
				+"Emp_Name: "+Name+"<br>"
				+"Emp_Email: "+email+"<br>"
				+"Emp_Mobile_no: "+M_No+"<br>"
				+"Emp_Salary: "+Salary;
	}
	@RequestMapping("/EmpManager")
	public String empManager() {
		int id=2;
		String Name="Faah";
		
		return "Emp_Manager_Id: "+id+"<br>"
		+"Emp_Manager_Name: "+Name;
	}
	@RequestMapping("/form")
	public String home() {
		return "register";
	}
	@RequestMapping("/register")
	@ResponseBody
	public String register(@RequestParam("name")String name,@RequestParam("email")String email) {
		return "Name : "+name+"<br> Email: "+email;
	}
	@RequestMapping("/login")
	public Object model(Model m) {
		m.addAttribute("name","Dinga");
		m.addAttribute("email", "Dinga@gmail.com");
		return m;
	}
	
    @RequestMapping("/reg")
	public ModelAndView mod() {
		ModelAndView m=new ModelAndView();
		m.addObject("name","Dinga");
		m.addObject("email", "Dinga@gmail.com");
		m.setViewName("logout");
		return m;
	}
    @RequestMapping("/empform")
    public String emp() {
    	return "Employee";
    }
    @PostMapping("/Employee")
    @ResponseBody
    public Object empd(@ModelAttribute Employee e) {
    	return "<table border=1>"+
                "<tr>"+
			          "<th>"+"Id"+"</th>"+
			          "<th>"+"Name"+"</th>"+
			          "<th>"+"Email"+"</th>"+
			          "<th>"+"Salary"+"</th>"+
			     "</tr>"+
			     "<tr>"+
		          "<td>"+e.getId()+"</td>"+
		          "<td>"+e.getName()+"</td>"+
		          "<td>"+e.getEmail()+"</td>"+
		          "<td>"+e.getSalary()+"</td>"+
		     "</tr>"+    
			"</table>";
    }
}
