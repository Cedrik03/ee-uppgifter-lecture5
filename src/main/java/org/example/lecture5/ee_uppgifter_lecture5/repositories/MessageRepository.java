package org.example.lecture5.ee_uppgifter_lecture5.repositories;

import org.example.lecture5.ee_uppgifter_lecture5.model.Message;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends ReactiveCrudRepository<Message, Long> {
}