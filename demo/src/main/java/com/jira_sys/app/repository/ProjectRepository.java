package com.jira_sys.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jira_sys.app.model.Project;
import com.jira_sys.app.model.User;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByOwner(User owner);
    List<Project> findByNameContainingIgnoreCase(String name);
}
