package in.newton;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EmployeeController {
	
	@GetMapping("/employee")
	public String returnData(Model model) {
	Employee e =new Employee();
	e.setName ("Prem");
    e.setSalary(100000);
    model.addAttribute("employee",e);
    return "employee.jsp";
		
		
	}
	
}
