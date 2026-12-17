package com.jai.service;

import java.util.List;

import com.jai.exception.ChatException;
import com.jai.exception.ProjectException;
import com.jai.exception.UserException;
import com.jai.model.Message;

public interface MessageService {

    Message sendMessage(Long senderId, Long chatId, String content) throws UserException, ChatException, ProjectException;

    List<Message> getMessagesByProjectId(Long projectId) throws ProjectException, ChatException;
}

