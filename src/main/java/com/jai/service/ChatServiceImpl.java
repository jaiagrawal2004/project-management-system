package com.jai.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jai.exception.ChatException;
import com.jai.exception.ProjectException;
import com.jai.model.Chat;
import com.jai.model.Project;
import com.jai.model.User;
import com.jai.repository.ChatRepository;
import com.jai.repository.ProjectRepository;
import com.jai.repository.UserRepository;

@Service
public class ChatServiceImpl implements ChatService {

    @Autowired
    private ChatRepository chatRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public Chat createChat(Chat chat) {
        return chatRepository.save(chat);
    }

    @Override
    public Chat getChatsByProjectId(Long projectId) throws ChatException, ProjectException {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectException("Project not found with id: " + projectId));
        Chat chat = project.getChat();
        if (chat == null) {
            throw new ChatException("Chat not found for project id: " + projectId);
        }
        return chat;
    }

    @Override
    public Chat addUsersToChat(Long chatId, List<Long> userIds) throws ChatException {
        Chat chat = chatRepository.findById(chatId)
                .orElseThrow(() -> new ChatException("Chat not found with id: " + chatId));

        List<User> usersToAdd = userRepository.findAllById(userIds);

        chat.getUsers().addAll(usersToAdd);

        return chatRepository.save(chat);
    }

    @Override
    public List<Chat> searchChatsByName(String name) throws ChatException {
        List<Chat> searchedChats = chatRepository.findByProjectNameContainingIgnoreCase(name);
        if (searchedChats != null) return searchedChats;
        throw new ChatException("Chats not available");
    }

    // Other methods as needed
}