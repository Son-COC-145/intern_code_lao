package com.lao.ads.event.consumer;

import com.lao.ads.event.BaseConsumerService;
import com.lao.ads.event.dto.receive.TestMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.retrytopic.RetryTopicConstants;
import org.springframework.kafka.support.converter.ConversionException;
import org.springframework.kafka.support.serializer.DeserializationException;
import org.springframework.messaging.converter.MessageConversionException;
import org.springframework.messaging.handler.invocation.MethodArgumentResolutionException;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnProperty(name = "spring.kafka.enable", havingValue = "true")
public class TestConsumer extends BaseConsumerService<TestMessage> {

    @RetryableTopic(
            kafkaTemplate = "kafkaTemplate",
            exclude = {
                    DeserializationException.class,
                    MessageConversionException.class,
                    ConversionException.class,
                    MethodArgumentResolutionException.class,
                    NoSuchMethodException.class,
                    ClassCastException.class
            },
            dltTopicSuffix = RetryTopicConstants.DEFAULT_DLT_SUFFIX,
            attempts = "1",
            backoff = @Backoff(delay = 3000, multiplier = 1.5, maxDelay = 15000)
    )
    @KafkaListener(
            topics = "${spring.kafka.topic-and-group.test-topic}",
            groupId = "${spring.kafka.topic-and-group.test-topic}",
            concurrency = "3",
            autoStartup = "${spring.kafka.enable:false}"
    )
    @Override
    public void receive(TestMessage data) {
        log.info("handle message: {}", data);
    }

    @Override
    public void receive(TestMessage data, Map<String, Object> headers) {

    }
}
