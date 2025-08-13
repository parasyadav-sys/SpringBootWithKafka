package com.paras.SpringBootWithKafkaconsumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class consumer {

    @Autowired
    KafkaTemplate<String,String> kafkaTemplate;


    @KafkaListener(topics=Appconstant.topic,groupId = Appconstant.groupid)
    public void listen(String str)
    {
        System.out.println(str);
    }

}
