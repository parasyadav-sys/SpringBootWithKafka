package com.paras.SpringBootWithKafka;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class producer
{
    @Autowired
    Appconstant appconstant;
    @Autowired
    KafkaTemplate<String,String> kafkaTemplate;
    @PostMapping("/location")
    public String sendLocaltion()
    {
        int x= (int) (Math.random() * 100);
        int y=(int) (Math.random()*100);
        String message=(x+","+y);

        kafkaTemplate.send(Appconstant.Topic,message);
        return "location updated  successfully";

    }

}

/*
zookeeper-server-start.bat C:\kafka_2.13-3.9.1\config\zookeeper.properties

kafka-server-start.bat C:\config\server.properties

kafka-topics.bat --create --topic my-topic --bootstrap-server localhost:9092

kafka-console-consumer.bat --topic my-topic --from-beginning --bootstrap-server localhost:9092

kafka-console-producer.bat --topic my-topic --bootstrap-server localhost:9092

 */
