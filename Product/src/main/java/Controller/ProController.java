package Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import Entity.product;

@Controller
public class ProController {
//	@RequestMapping("/details")
//	public String details() {
//		int id=1;
//		String Name="Iphone 18Pro Max";
//		double Price=100000.00;
//		int quantity=1;
//		return "Pro_Id: "+id+"<br>"+"Pro_Name: "+Name+"<br>"+"Price: "+Price+"<br>"+"Quantity: "+quantity;
//	}
//	@RequestMapping("/company")
//	public String Company() {
//		String Name="APPLE";
//		String Model="18Pro Max";
//		
//		return "Brand: "+Name+"<br>"+"Phone_Model: "+Model;
//	}
//	@RequestMapping("/form")
//	public String home() {
//		return "register";
//	}
//	@RequestMapping("/register")
//	@ResponseBody
//	public String register(@RequestParam("id")String id,@RequestParam("name")String name,@RequestParam("price")String price,@RequestParam("quantity")String quantity) {
//		return "Id: "+id+"<br> Name: "+name+"<br> Price: "+price+"<br>Quntity: "+quantity;
//	} 
	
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
    @RequestMapping("/proform")
    public String pro() {
    	return "product";
    }
    
    @PostMapping("/product")
    @ResponseBody
    public Object product(@ModelAttribute product p) {
    	return "<table border=1>"+
                "<tr>"+
			          "<th>"+"Id"+"</th>"+
			          "<th>"+"Name"+"</th>"+
			          "<th>"+"Email"+"</th>"+
			          "<th>"+"Brand"+"</th>"+
			     "</tr>"+
			     "<tr>"+
		          "<td>"+p.getId()+"</td>"+
		          "<td>"+p.getName()+"</td>"+
		          "<td>"+p.getEmail()+"</td>"+
		          "<td>"+p.getBrand()+"</td>"+
		     "</tr>"+    
			"</table>";
    }
}
