package com.lao.ads.event.producer;

import com.lao.ads.event.BaseProducerService;
import com.lao.ads.event.dto.send.TestSendMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@ConditionalOnProperty(name = "spring.kafka.enable", havingValue = "true")
public class TestProducer extends BaseProducerService<TestSendMessage> {

    @Value("${spring.kafka.topic-and-group.test-topic}")
    private String topic;

    public TestProducer(KafkaTemplate<String, TestSendMessage> kafkaTemplate) {
        super(kafkaTemplate);
    }

    @Override
    protected String getTopicName() {
        return topic;
    }

    @Override
    protected void handleFailure() {

    }
}
