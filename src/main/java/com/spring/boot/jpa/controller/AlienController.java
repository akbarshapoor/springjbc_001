package com.spring.boot.jpa.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.spring.boot.jpa.Alien;
import com.spring.boot.jpa.dao.Aliendao;

@RestController
public class AlienController {
	
	@Autowired
	Aliendao aliendao;
	
	@GetMapping("/")
	public String home()
	{
		
		return "home.jsp";
	}
	
	@PostMapping("/aliens")
	public Alien addAlien(@RequestBody Alien alien)
	{
		aliendao.save(alien);
		return alien;
	}
	

	@GetMapping("/fetch")
	public String getAlien()
	{
		
		return "fetchpage.jsp";
	}
	/*@GetMapping("/getAlien")
	public ModelAndView getAlien(@RequestParam int id)
	{
		ModelAndView view=new ModelAndView("showpage.jsp");
		Alien alien=aliendao.findById(id).orElse(new Alien());
		
		System.out.println("aliendao.findByTech(java)");
		System.out.println(aliendao.findByTech("java"));
		System.out.println("aliendao.findByIdGreaterThan(101)");
		System.out.println(aliendao.findByIdGreaterThan(101));
		System.out.println("findByTechSorted!!");
		System.out.println(aliendao.findByTechSorted("java"));
		view.addObject(alien);
		
		
		return view;
		
		
		
	}*/
	
	@GetMapping("/aliens/{aid}")
	
	public Optional<Alien> getAliens(@PathVariable("aid") int id)
	
	{
		return aliendao.findById(id);
	}
	@GetMapping("/aliens")
	
	public List<Alien> getAliens()
	
	{
		return aliendao.findAll();
	}
	
	@DeleteMapping(path = "/aliens/{aid}")
	public String deleteAlien(@PathVariable("aid") int id)
	{
		Alien alien=aliendao.getOne(id);
		aliendao.delete(alien);
		return "Deleted";
	}
	
	@PutMapping(path="/aliens")
	public Alien UpdateOrSaveAlien(@RequestBody Alien alien)
	{
		aliendao.save(alien);
		return alien;
	}
	
	

}
