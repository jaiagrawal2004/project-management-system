package com.jai.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jai.exception.ChatException;
import com.jai.exception.ProjectException;
import com.jai.model.Chat;
import com.jai.model.Project;
import com.jai.model.User;
import com.jai.repository.ProjectRepository;
import com.jai.repository.UserRepository;
import com.jai.request.CreateChat;
import com.jai.service.ChatService;

@RestController
@RequestMapping("/api/chats")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/create")
    public ResponseEntity<Chat> createChat(@RequestBody CreateChat req) throws ProjectException {
        Project project = projectRepository.findById(req.getProjectId())
                .orElseThrow(() -> new ProjectException("Project not found with id: " + req.getProjectId()));

        List<User> users = userRepository.findAllById(req.getUserIds());

        Chat chat = new Chat();
        chat.setProject(project);
        chat.setUsers(users);

        Chat createdChat = chatService.createChat(chat);
        return ResponseEntity.ok(createdChat);
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<Chat> getChatsByProjectId(@PathVariable Long projectId)
            throws ChatException, ProjectException {
        Chat chat = chatService.getChatsByProjectId(projectId);
        return ResponseEntity.ok(chat);
    }

    @PostMapping("/{chatId}/addUsers")
    public ResponseEntity<Chat> addUsersToChat(@PathVariable Long chatId,
                               @RequestParam List<Long> userIds) throws ChatException {
        Chat addedUsersToChat = chatService.addUsersToChat(chatId, userIds);
        return ResponseEntity.ok(addedUsersToChat);
    }

    // Other endpoints as needed
}