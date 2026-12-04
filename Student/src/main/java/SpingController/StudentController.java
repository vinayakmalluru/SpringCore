package SpingController;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;



@Controller

public class StudentController {
	@RequestMapping("/details")
	public String details() {
		int rollno=21;
		String Name="King";
		String Section="10A";
		String Grade="A+";
		String School_Name="Delhi_Public_School";
		return "Roll No: " + rollno + "<br>"
	     + "Name: " + Name + "<br>"
	     + "Section: " + Section + "<br>"
	     + "Grade: " + Grade + "<br>"
	     + "School Name: " + School_Name;
	}
	@RequestMapping("/ParentDetails")
	public String ParentDetails() {
		String Father_Name="Alex";
		String Mother_Name="Sofia";
		return "Father Name: " + Father_Name + "<br>"
	     + "Mother Name: " + Mother_Name;
	}
	
	@RequestMapping("/form")
	public String home() {
		return "register";
	}
	
	@RequestMapping("/register")
	@ResponseBody
	public String register(@RequestParam("name")String name,@RequestParam("email")String email) {
		return "Name: "+name+"<br> Email: "+email;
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
    @RequestMapping("/stdform")
	public String stu() {
		return "student";
	}
	@PostMapping("/student")
	@ResponseBody
	public Object student(@ModelAttribute Entity.student s) {
		return "<table border=1>"+
	                 "<tr>"+
				          "<th>"+"Id"+"</th>"+
				          "<th>"+"Name"+"</th>"+
				          "<th>"+"Email"+"</th>"+
				          "<th>"+"Marks"+"</th>"+
				     "</tr>"+
				     "<tr>"+
			          "<td>"+s.getId()+"</td>"+
			          "<td>"+s.getName()+"</td>"+
			          "<td>"+s.getEmail()+"</td>"+
			          "<td>"+s.getMarks()+"</td>"+
			     "</tr>"+    
				"</table>";
				
	}
}
