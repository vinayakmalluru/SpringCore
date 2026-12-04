package Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import Entity.BankEntity;

@Controller
public class BankController {
	
	
	@RequestMapping("/form")
	public String stu() {
		return "login";
	}
	@PostMapping("/bank")
	@ResponseBody
	public Object student(@ModelAttribute BankEntity b) {
		return "<table border=1>"+
	                 "<tr>"+
				          "<th>"+"Account Holder Name"+"</th>"+
				          "<th>"+"Email"+"</th>"+
				          "<th>"+"Mobile"+"</th>"+
				          "<th>"+"Account Type"+"</th>"+
				          "<th>"+"Amount Deposit"+"</th>"+
				     "</tr>"+
				     "<tr>"+
			          "<td>"+b.getName()+"</td>"+
			          "<td>"+b.getEmail()+"</td>"+
			          "<td>"+b.getMobile()+"</td>"+
			          "<td>"+b.getType()+"</td>"+
			          "<td>"+b.getDeposit()+"</td>"+
			     "</tr>"+    
				"</table>";
				
	}
}
