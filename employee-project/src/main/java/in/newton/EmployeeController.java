package in.newton;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
@Controller
public class EmployeeController {
	private EntityManagerFactory emf;
	
	public EmployeeController(EntityManagerFactory emf) {
		this.emf = emf; 
	}

	@GetMapping("/employee")
	public ModelAndView returnData(ModelAndView modelMap) {
		Employee e=new Employee();
		e.setName("Rishav");
		e.setSalary(10000);
		modelMap.addObject("employee",e);
		modelMap.setViewName( "employee.jsp");
		
		
		return modelMap;
	} 
	
	@PostMapping("/employee")
	public String addEmployee(HttpServletRequest request ,Model model) {
		
		
		String dept=request.getParameter("dept");
		String name=request.getParameter("name");
		String salary=request.getParameter("sal");
		Employee e=new Employee();
		e.setName(name);
		e.setDept(dept);
		e.setSalary(Double.parseDouble(salary));
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		em.persist(e);
		et.commit();
		model.addAttribute("message", "Record Inserted Successfully");
		return "result.jsp";
		
		
	}
	 @GetMapping("/form")
	    public String displayForm() {
	        return "form.jsp";
	    }
}