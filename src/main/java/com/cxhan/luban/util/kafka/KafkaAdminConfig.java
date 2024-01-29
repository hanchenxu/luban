package com.cxhan.luban.util.kafka;

import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Properties;

@Configuration
public class KafkaAdminConfig {
    /**
     * 读取kafka地址配置
     */
//    @Value("${spring.kafka.bootstrap-servers}")
    private String kafkaServerURL = "127.0.0.1:9092";

    /**
     * 注入一个kafka管理实例
     *
     * @return kafka管理对象
     */
    @Bean
    public AdminClient adminClient() {
        Properties properties = new Properties();
        properties.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaServerURL);
        return AdminClient.create(properties);
    }
}
