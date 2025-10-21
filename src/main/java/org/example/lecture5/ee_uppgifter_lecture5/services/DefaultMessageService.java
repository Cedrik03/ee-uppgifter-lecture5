package org.example.lecture5.ee_uppgifter_lecture5.services;

import org.example.lecture5.ee_uppgifter_lecture5.model.Message;
import org.example.lecture5.ee_uppgifter_lecture5.repositories.MessageRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class DefaultMessageService implements MessageService {

    private final MessageRepository repository;

    public DefaultMessageService(MessageRepository repository) {
        this.repository = repository;
    }

    @Override
    public Flux<Message> getAllMessages() {
        return repository.findAll();
    }

    @Override
    public Mono<Message> getMessageById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Mono<Message> createMessage(Message message) {
        Message newMessage = new Message(null, message.message(), LocalDateTime.now());
        return repository.save(newMessage);
    }
}
