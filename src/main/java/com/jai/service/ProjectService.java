package com.jai.service;

import java.util.List;

import com.jai.exception.ChatException;
import com.jai.exception.ProjectException;
import com.jai.exception.UserException;
import com.jai.model.Chat;
import com.jai.model.Project;
import com.jai.model.User;

public interface ProjectService {
	Project createProject(Project project, Long userId) throws UserException;

	List<Project> getProjectsByOwner(User owner) throws ProjectException;

	List<Project> getProjectsByTeam(User user,String category,String tag) throws ProjectException;


	Project getProjectById(Long projectId) throws ProjectException;

	String deleteProject(Long projectId,Long userId) throws UserException;

	Project updateProject(Project updatedProject, Long id) throws ProjectException;
	
	List<Project> searchProjects(String keyword, User user) throws ProjectException;

	void addUserToProject(Long projectId, Long userId) throws UserException, ProjectException;

	void removeUserFromProject(Long projectId, Long userId) throws UserException, ProjectException;

	Chat getChatByProjectId(Long projectId) throws ProjectException, ChatException;


	
}
