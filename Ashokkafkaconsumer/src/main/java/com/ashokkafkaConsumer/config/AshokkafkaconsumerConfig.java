package com.ashokkafkaConsumer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;

import com.ashokkafkaproducer.entity.Customer;


@Configuration
@EnableKafka
public class AshokkafkaconsumerConfig {
	
	 @Bean
	    public ConcurrentKafkaListenerContainerFactory<String, Customer> kafkaListenerContainerFactory(
	            ConsumerFactory<String, Customer> consumerFactory) {
	        ConcurrentKafkaListenerContainerFactory<String, Customer> factory =
	                new ConcurrentKafkaListenerContainerFactory<>();
	        factory.setConsumerFactory(consumerFactory);
	        return factory;
	    }


	
}
