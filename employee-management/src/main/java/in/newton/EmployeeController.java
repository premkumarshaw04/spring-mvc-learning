package in.newton;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class EmployeeController {

//	Using Model--------------------------------------
//	@GetMapping("/employee")
//	public String returnData(Model model) {
//		Employee e =new Employee();
//		e.setName ("Prem");
//    	e.setSalary(100000);
//    	model.addAttribute("employee",e);
//    	return "employee.jsp";
//	}
	
//	using Model Map--------------------------------------
//	@GetMapping("/employee")
//	public String returnData(ModelMap modelMap) {
//		Employee e =new Employee();
//		e.setName ("Prem");
//	    e.setSalary(100000);
//	    modelMap.put("employee",e);
//	    return "employee.jsp";
//	}
	
	
//	Using ModelAndView--------------------------------------
	@GetMapping("/employee")
	public ModelAndView returnData(ModelAndView model) {
		Employee e =new Employee();
		e.setName ("Raj");
	    e.setSalary(100000);
	    model.addObject("employee",e);
	    model.setViewName("employee.jsp");
	    return model;
	}
	
}
