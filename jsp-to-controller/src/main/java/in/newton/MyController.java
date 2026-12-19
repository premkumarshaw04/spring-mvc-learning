package in.newton;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class MyController {
//	@PostMapping("/send")
//	public String recieveData(HttpServletRequest request, Model model) {
//		String name = request.getParameter("name");
//		String department = request.getParameter("dept");
//		model.addAttribute("name", name);
//		model.addAttribute("dept", department);
//		return "result.jsp";
//	}
	
	@PostMapping("/show")
	public String recieveData(@ModelAttribute User user) {
		System.out.println(user);
		return "result.jsp";
	}
}
