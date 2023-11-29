package com.cxhan.luban.model.request;

import lombok.Data;

@Data
public class KafkaMessage {
    public String topicName;
    public String message;
}
