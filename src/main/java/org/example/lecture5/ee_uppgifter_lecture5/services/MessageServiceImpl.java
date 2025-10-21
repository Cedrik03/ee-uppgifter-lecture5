package org.example.lecture5.ee_uppgifter_lecture5.services;

import org.example.lecture5.ee_uppgifter_lecture5.model.Message;
import org.example.lecture5.ee_uppgifter_lecture5.repositories.MessageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@Primary
public class MessageServiceImpl implements MessageService {

    private static final Logger log = LoggerFactory.getLogger(MessageServiceImpl.class);
    private final MessageRepository messageRepository;

    public MessageServiceImpl(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @Override
    public Flux<Message> getAllMessages() {
        log.info("Hämtar alla meddelanden...");
        return messageRepository.findAll();
    }

    @Override
    public Mono<Message> getMessageById(Long id) {
        log.info("Hämtar meddelande med ID: {}", id);
        return messageRepository.findById(id);
    }

    @Override
    public Mono<Message> createMessage(Message message) {
        log.info("Skapar nytt meddelande: {}", message.message());

        Message newMessage = new Message(
                null,
                message.message(),
                LocalDateTime.now(),
        true);

        return messageRepository.save(newMessage)
                .doOnSuccess(saved -> log.info("Meddelande sparat med ID: {}", saved.id()))
                .doOnError(error -> log.error("Fel vid sparande av meddelande", error));
    }
}
// Uppgift 5,5 = Inte bra att skriva in datumet på det anvisade sättet för att det kan bli fel format och att den inte napassar sig efetr olika tidszoner.
// Istället kan man sätta datumet automatiskt med LocalDateTime.now()