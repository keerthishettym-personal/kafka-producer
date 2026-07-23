package com.learning.kafka.controller;

import com.learning.kafka.model.Course;
import com.learning.kafka.service.KafkaProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

  private final KafkaProducerService kafkaProducerService;

  public KafkaController(KafkaProducerService kafkaProducerService) {
    this.kafkaProducerService = kafkaProducerService;
  }

  @PostMapping("/add-course")
  public ResponseEntity<String> addCourse(@RequestBody Course course) {
    String response = kafkaProducerService.sendMessage(course);
    return new ResponseEntity<>(response, HttpStatus.OK);
  }
}
