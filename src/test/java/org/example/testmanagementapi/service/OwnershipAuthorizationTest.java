package org.example.testmanagementapi.service;

import org.example.testmanagementapi.dao.AppUserDao;
import org.example.testmanagementapi.dao.ProjectDao;
import org.example.testmanagementapi.dao.TasksDao;
import org.example.testmanagementapi.dto.CreateProjectRequest;
import org.example.testmanagementapi.dto.CreateTaskRequest;
import org.example.testmanagementapi.dto.UpdateProjectRequest;
import org.example.testmanagementapi.dto.UpdateTaskRequest;
import org.example.testmanagementapi.entity.AppUser;
import org.example.testmanagementapi.entity.Project;
import org.example.testmanagementapi.entity.Role;
import org.example.testmanagementapi.entity.Tasks;
import org.example.testmanagementapi.exception.ProjectNotFoundException;
import org.example.testmanagementapi.exception.TaskNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class OwnershipAuthorizationTest {

    private final AppUserDao userDao = mock(AppUserDao.class);
    private final ProjectDao projectDao = mock(ProjectDao.class);
    private final TasksDao tasksDao = mock(TasksDao.class);
    private final CurrentUserService currentUserService = new CurrentUserService(userDao);
    private final ProjectService projectService = new ProjectService(projectDao, tasksDao, currentUserService);
    private final TasksService tasksService = new TasksService(tasksDao, projectService, currentUserService);

    private final Authentication userAuth = authentication("alice", "ROLE_USER");
    private final Authentication adminAuth = authentication("admin", "ROLE_ADMIN");

    private AppUser user;
    private Project otherProject;
    private Tasks otherTask;

    @BeforeEach
    void setUp() {
        user = new AppUser();
        user.setId(1L);
        user.setUserName("alice");

        AppUser admin = new AppUser();
        admin.setId(99L);
        admin.setRole(Role.ADMIN);

        AppUser otherUser = new AppUser();
        otherUser.setId(2L);
        otherProject = new Project("Bob's project", "Private");
        otherProject.setId(10L);
        otherProject.setOwner(otherUser);

        otherTask = new Tasks("Bob's task", null, null);
        otherTask.setId(20L);
        otherTask.setProject(otherProject);

        when(userDao.findByUserName("alice")).thenReturn(Optional.of(user));
        when(userDao.findByUserName("admin")).thenReturn(Optional.of(admin));
    }

    @Test
    void createProjectUsesAuthenticatedOwner() {
        when(projectDao.save(any(Project.class))).thenAnswer(invocation -> {
            Project project = invocation.getArgument(0);
            assertSame(user, project.getOwner());
            return project;
        });

        projectService.createProject(new CreateProjectRequest("Mine", null), userAuth);
        verify(projectDao).save(any(Project.class));
    }

    @Test
    void userCannotReadEditOrDeleteAnotherUsersProject() {
        when(projectDao.findByIdAndOwner_Id(10L, 1L)).thenReturn(Optional.empty());

        assertThrows(ProjectNotFoundException.class, () -> projectService.getProjectById(10L, userAuth));
        assertThrows(ProjectNotFoundException.class, () -> projectService.editProject(
                10L, new UpdateProjectRequest("Changed", null), userAuth));
        assertThrows(ProjectNotFoundException.class, () -> projectService.deleteProject(10L, userAuth));

        verify(projectDao, never()).findById(10L);
        verify(projectDao, never()).save(any());
        verify(projectDao, never()).delete(any());
        verifyNoInteractions(tasksDao);
    }

    @Test
    void projectListIsScopedToUser() {
        Project mine = new Project("Mine", null);
        mine.setId(11L);
        mine.setOwner(user);
        when(projectDao.findAllByOwner_Id(1L)).thenReturn(List.of(mine));

        assertEquals(List.of(11L), projectService.findAllProject(userAuth).stream()
                .map(response -> response.id()).toList());
        verify(projectDao, never()).findAll();
    }

    @Test
    void userCanReadAndEditOwnProject() {
        Project mine = new Project("Mine", null);
        mine.setId(11L);
        mine.setOwner(user);
        when(projectDao.findByIdAndOwner_Id(11L, 1L)).thenReturn(Optional.of(mine));
        when(projectDao.save(mine)).thenReturn(mine);

        assertEquals(11L, projectService.getProjectById(11L, userAuth).id());
        assertEquals("Updated", projectService.editProject(
                11L, new UpdateProjectRequest("Updated", null), userAuth).name());
        assertSame(user, mine.getOwner());
    }

    @Test
    void userCannotCreateOrListTasksInAnotherUsersProject() {
        when(projectDao.findByIdAndOwner_Id(10L, 1L)).thenReturn(Optional.empty());

        assertThrows(ProjectNotFoundException.class, () -> tasksService.createTask(
                10L, new CreateTaskRequest("New task", null, null, null), userAuth));
        assertThrows(ProjectNotFoundException.class, () -> tasksService.findByProjectId(10L, userAuth));
        verifyNoInteractions(tasksDao);
    }

    @Test
    void userCannotReadEditOrDeleteAnotherUsersTask() {
        when(tasksDao.findByIdAndProject_Owner_Id(20L, 1L)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> tasksService.getById(20L, userAuth));
        assertThrows(TaskNotFoundException.class, () -> tasksService.editTask(
                20L, new UpdateTaskRequest("Changed", null, null, null, null), userAuth));
        assertThrows(TaskNotFoundException.class, () -> tasksService.deleteTask(20L, userAuth));

        verify(tasksDao, never()).findById(20L);
        verify(tasksDao, never()).save(any());
        verify(tasksDao, never()).delete(any());
    }

    @Test
    void taskListIsScopedToProjectOwner() {
        Project mine = new Project("Mine", null);
        mine.setId(11L);
        mine.setOwner(user);
        Tasks task = new Tasks("Mine", null, null);
        task.setId(21L);
        task.setProject(mine);
        when(tasksDao.findAllByProject_Owner_Id(1L)).thenReturn(List.of(task));

        assertEquals(List.of(21L), tasksService.getAllTask(userAuth).stream()
                .map(response -> response.id()).toList());
        verify(tasksDao, never()).findAll();
    }

    @Test
    void adminCanReadAndListAllProjectsAndTasks() {
        when(projectDao.findById(10L)).thenReturn(Optional.of(otherProject));
        when(projectDao.findAll()).thenReturn(List.of(otherProject));
        when(tasksDao.findById(20L)).thenReturn(Optional.of(otherTask));
        when(tasksDao.findAll()).thenReturn(List.of(otherTask));

        assertEquals(10L, projectService.getProjectById(10L, adminAuth).id());
        assertEquals(1, projectService.findAllProject(adminAuth).size());
        assertEquals(20L, tasksService.getById(20L, adminAuth).id());
        assertEquals(1, tasksService.getAllTask(adminAuth).size());
    }

    @Test
    void disabledOrMissingUserIsDenied() {
        user.setEnabled(false);
        assertThrows(AccessDeniedException.class, () -> projectService.findAllProject(userAuth));
        assertThrows(AccessDeniedException.class, () -> tasksService.getAllTask(null));
        verifyNoInteractions(projectDao, tasksDao);
    }

    private static Authentication authentication(String username, String authority) {
        return new UsernamePasswordAuthenticationToken(username, null,
                List.of(new SimpleGrantedAuthority(authority)));
    }
}
