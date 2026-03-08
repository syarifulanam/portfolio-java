package com.syariful.portfolio.controller;

import com.syariful.portfolio.model.Project;
import org.springframework.ui.Model;
import com.syariful.portfolio.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final ProjectService projectService;

    public AdminController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/projects")
    public String adminPage(Model model){

        model.addAttribute("project", new Project());

        return "admin-project";
    }

    @PostMapping("/projects/save")
    public String save(Project project){

        projectService.save(project);

        return "redirect:/projects";
    }

}
