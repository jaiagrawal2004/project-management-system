package com.jai.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jai.model.Chat;
import com.jai.model.Project;

public interface ChatRepository extends JpaRepository<Chat, Long> {
    

	Chat findByProject(Project projectById);
	
	List<Chat> findByProjectNameContainingIgnoreCase(String projectName);
}

