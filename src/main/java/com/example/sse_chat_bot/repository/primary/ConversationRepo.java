package com.example.sse_chat_bot.repository.primary;

import com.example.sse_chat_bot.entity.primary.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversationRepo extends JpaRepository<Conversation, Long> {
}
