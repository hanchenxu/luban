package com.cxhan.luban.util.kafka;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


@Slf4j
//@Component
public class MyKafkaConsumer {

    @KafkaListener(topics = {"kafka-luban"})
    public void listenMessage(ConsumerRecord<?, ?> record) {
        String topic = record.topic();
        Object message = record.value();
        log.info("消息消费成功：topic - " + topic + " ,message - " + message);
    }
}
