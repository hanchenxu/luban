package com.cxhan.luban.controller;

import com.cxhan.luban.model.request.KafkaMessage;
import com.cxhan.luban.model.response.R;
import com.cxhan.luban.util.kafka.KafkaConsumerContext;
import com.cxhan.luban.util.kafka.KafkaDynamicConsumerFactory;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@CrossOrigin
@RestController()
@RequestMapping("/kafka")
@Slf4j
public class KafkaController {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    @Autowired
    private KafkaDynamicConsumerFactory factory;

    /**
     * 在需要删除Topic的地方自动装配AdminClient对象
     */
    @Autowired
    private AdminClient adminClient;

    /**
     * kafka消息发送
     * @param kafkaMessage
     * @return
     */
    @PostMapping("/sendMessage")
    public R sendMessage(@RequestBody KafkaMessage kafkaMessage) {
        log.info("topic name is : " + kafkaMessage.getTopicName());
        log.info("message is : " + kafkaMessage.getMessage());
        kafkaTemplate.send(kafkaMessage.getTopicName(), kafkaMessage.getMessage());
        return R.ok();
    }

    /**
     * 动态创建消费者
     * @param topicName
     * @param groupId
     * @return
     * @throws ClassNotFoundException
     */
    @GetMapping("/createConsumer/{topicName}/{groupId}")
    public R createConsumer(@PathVariable String topicName, @PathVariable String groupId) throws ClassNotFoundException {
        KafkaConsumer<String, String> consumer = factory.createConsumer(topicName, groupId);
        KafkaConsumerContext.addConsumerTask(groupId, consumer);
        return R.ok().message("创建成功");
    }

    /**
     * 移除消费者
     * @param groupId
     * @return
     */
    @PostMapping("/removeConsumer/{groupId}")
    public R removeConsumer(@PathVariable String groupId) {
        KafkaConsumerContext.removeConsumerTask(groupId);
        return R.ok();
    }

    @GetMapping("/deleteTopic/{topicId}")
    public R deleteTopic(@PathVariable String topicId) {
        adminClient.deleteTopics(Collections.singleton(topicId));
        return R.ok().message("删除Topic完成！");
    }


}
