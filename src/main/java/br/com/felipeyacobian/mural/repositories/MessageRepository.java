package br.com.felipeyacobian.mural.repositories;

import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public class MessageRepository {

    private final IMessageDAO dao;

    public MessageRepository(IMessageDAO dao) {
        this.dao = dao;
    }

    public void save(Message message) {

        message.setTimestamp(
                new Date().toString()
        );

        dao.save(message);
    }

    public List<Message> getMessages() {
        return dao.findAllOrderedByIdDesc();
    }
}