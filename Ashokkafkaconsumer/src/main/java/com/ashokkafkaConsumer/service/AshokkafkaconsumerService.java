package com.ashokkafkaConsumer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.ashokkafkaConsumer.constants.AshokkafkaconsumerConstants;
import com.ashokkafkaproducer.entity.Customer;

@Service
public class AshokkafkaconsumerService {
	
	
	@KafkaListener(topics = AshokkafkaconsumerConstants.TOPIC,groupId = AshokkafkaconsumerConstants.GROUP_ID)
	public Customer consume(Customer c) {
		
		System.out.println("Mesage Recived from Kafka Topic : "+c);
		
		return c;
	}

}
