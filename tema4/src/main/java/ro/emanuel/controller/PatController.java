package ro.emanuel.controller;

import java.sql.SQLException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import ro.emanuel.dao.PatDAO;
import ro.emanuel.pojo.Pat;

@Controller
public class PatController {
	
	@GetMapping("/pat")
	public ModelAndView detaliiPat(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Pat pat = PatDAO.getPatById(id);

		if (pat != null) {
			map.put("x", pat);
			return new ModelAndView("pat.jsp", map);
		}

		map.put("errMsg", "Patul cu id-ul " + id + " nu a fost gasit");

		return new ModelAndView("error.jsp", map);
	}
	
}