package com.syariful.portfolio.service;

import com.syariful.portfolio.model.Project;
import com.syariful.portfolio.repository.ProjectRepository;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<Project> findAll() {
        List<Project> projects = new ArrayList<>();
        try {
            // Folder di static/images
            File folder = new ClassPathResource("static/images").getFile();
            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile()) {
                        // Buat object Project dummy
                        Project p = new Project();
                        p.setTitle(file.getName()); // bisa diganti judul lain
                        p.setDescription("Auto-generated project for " + file.getName());
                        p.setImage(file.getName());
                        projects.add(p);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return projects;
    }
    public Project save(Project project) {
        return projectRepository.save(project);
    }
}
