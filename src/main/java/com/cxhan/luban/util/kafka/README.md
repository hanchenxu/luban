# Jmeter性能测试脚本处理工具介绍

本工具主要功能点有4个：

- 发送Kafka消息
- 创建监听者
- 移除监听者
- 删除topic

## 发送Kafka消息

- 命令：java -jar luban-0.0.1-SNAPSHOT.jar kafka sendMessage [topic] [message]
- 参数：kafka-使用kafka工具，sendMessage-发送消息，topic-topic，message-消息体
- 示例：java -jar luban-0.0.1-SNAPSHOT.jar kafka sendMessage topic-a message-info
- 效果：发出一条Kafka消息

## 创建监听者

- 命令：java -jar luban-0.0.1-SNAPSHOT.jar kafka createConsumer [topic] [group]
- 参数：kafka-使用kafka工具，createConsumer-创建监听者，topic-topic，group-分组
- 示例：java -jar luban-0.0.1-SNAPSHOT.jar kafka sendMessage topic-a group-a
- 效果：创建group-a分组的一个监听者，监听topic-a

## 移除监听者

- 命令：java -jar luban-0.0.1-SNAPSHOT.jar kafka removeConsumer [group]
- 参数：kafka-使用kafka工具，removeConsumer-移除监听者，group-分组
- 示例：java -jar luban-0.0.1-SNAPSHOT.jar kafka sendMessage group-a
- 效果：移除group-a分组的监听者

## 删除topic

- 命令：java -jar luban-0.0.1-SNAPSHOT.jar kafka deleteTopic [topic]
- 参数：kafka-使用kafka工具，deleteTopic-删除topic，group-分组
- 示例：java -jar luban-0.0.1-SNAPSHOT.jar kafka deleteTopic topic-a
- 效果：删除topic-a（有监听者时无法删除）