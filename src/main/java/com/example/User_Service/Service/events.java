package com.example.User_Service.Service;


import com.example.User_Service.Model.BookModel;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class events {


    //one event: send suggestion for new books

    private final NewTopic topic;

    @Autowired
    private final KafkaTemplate<String , BookModel> bookEvent;

    public events(NewTopic topic, KafkaTemplate<String, BookModel> bookEvent) {
        this.topic = topic;
        this.bookEvent = bookEvent;
    }

    public void sendEvent(BookModel bm){
        Message<BookModel> message = MessageBuilder.withPayload(bm)
                .setHeader(KafkaHeaders.TOPIC,topic.name())
                .build();

        bookEvent.send(message);
    }
}
