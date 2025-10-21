package org.example.lecture5.ee_uppgifter_lecture5.exceptions;

public class MessageNotFoundException extends RuntimeException {
    public MessageNotFoundException(Long id) {
        super("Message with ID " + id + " not found");
    }
}
