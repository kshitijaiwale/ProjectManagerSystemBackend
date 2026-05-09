package com.jira_sys.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jira_sys.app.model.ProjectMember;
import com.jira_sys.app.model.Project;
import com.jira_sys.app.model.User;
import java.util.Optional;
import java.util.List;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, Long> {
    Optional<ProjectMember> findByProjectAndUser(Project project, User user);
    List<ProjectMember> findByProject(Project project);
    List<ProjectMember> findByUser(User user);
}
