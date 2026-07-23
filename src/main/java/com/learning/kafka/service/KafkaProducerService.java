package com.learning.kafka.service;

import com.learning.kafka.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

  @Autowired
  private KafkaTemplate<String, Course> kafkaTemplate;

  public String sendMessage(Course course) {
    kafkaTemplate.send("learning", "course", course);
    return "Course Message sent to Kafka topic successfully";
  }
}
