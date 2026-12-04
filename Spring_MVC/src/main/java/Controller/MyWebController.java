package Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import StudentEntity.Student;

@Controller
public class MyWebController {
//	@RequestMapping("/form")
//	public String home() {
//		return "register";
//	}
//	
//	@RequestMapping("/register")
//	@ResponseBody
//	public String register(@RequestParam("name")String name,@RequestParam("email")String email) {
//		return "Name: "+name+"<br> Email: "+email;
//	}
//	@RequestMapping("/login")
//	public Object model(Model m) {
//		m.addAttribute("name","Dinga");
//		m.addAttribute("email", "Dinga@gmail.com");
//		return m;
//	}
//	
//    @RequestMapping("/reg")
//	public ModelAndView mod() {
//		ModelAndView m=new ModelAndView();
//		m.addObject("name","Dinga");
//		m.addObject("email", "Dinga@gmail.com");
//		m.setViewName("logout");
//		return m;
//	}
	@RequestMapping("/stdform")
	public String stu() {
		return "student";
	}
	@PostMapping("/student")
	@ResponseBody
	public Object student(@ModelAttribute Student st) {
		return "<table border=1>"+
	                 "<tr>"+
				          "<th>"+"Id"+"</th>"+
				          "<th>"+"Name"+"</th>"+
				          "<th>"+"Email"+"</th>"+
				          "<th>"+"Mobile"+"</th>"+
				     "</tr>"+
				     "<tr>"+
			          "<td>"+st.getId()+"</td>"+
			          "<td>"+st.getName()+"</td>"+
			          "<td>"+st.getEmail()+"</td>"+
			          "<td>"+st.getMobile()+"</td>"+
			     "</tr>"+    
				"</table>";
				
	}
}
