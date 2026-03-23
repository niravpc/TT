package com.grownited.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.grownited.entity.ProjectEntity;
import com.grownited.repository.ProjectRepository;
import org.springframework.web.bind.annotation.RequestParam;


//Logic       DataBase    ?        ?
//Controller, Repository, Service, Component 
@Controller
public class ProjectController {

	//Singleton design pattern
	@Autowired  // inject
	ProjectRepository projectRepository;
	
	@GetMapping("newProject")
	public String newProject() {
		return "NewProject";
	}
	
	// after writing this you have to create new jsp for (URL) --> return "URL";
	
	@PostMapping("/createProject")
	public String saveProject(ProjectEntity projectEntity) {
		
		//insert 
		projectRepository.save(projectEntity);
		return "redirect:/projectList";
	}
	
	@GetMapping("/projectList")
	public String projectList(Model model) {
		//select * from projects ;
		//1
		//2
		//3
		//4
		//List<Entity>
		List<ProjectEntity> projectList = projectRepository.findAll();
		model.addAttribute("projectList",projectList);//
		
		return "ProjectList";
	}
	
	@GetMapping("/deleteProject")
	public String deleteProject(Integer projectId) {
		projectRepository.deleteById(projectId);
		return "redirect:/projectList";//do not open jsp , open another url -> projectList
	}
	
}
