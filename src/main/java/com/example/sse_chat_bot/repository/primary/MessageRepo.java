package com.example.sse_chat_bot.repository.primary;

import com.example.sse_chat_bot.entity.primary.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepo extends JpaRepository<Message, Long> {
}
