package org.example.lecture5.ee_uppgifter_lecture5.services;

import org.example.lecture5.ee_uppgifter_lecture5.model.Message;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface MessageService {
    Flux<Message> getAllMessages();
    Mono<Message> getMessageById(Long id);
    Mono<Message> createMessage(Message message);
}
