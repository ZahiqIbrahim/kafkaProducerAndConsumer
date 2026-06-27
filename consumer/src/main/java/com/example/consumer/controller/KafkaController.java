package com.example.consumer.controller;

import com.example.consumer.model.Course;
import com.example.consumer.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaService kafkaService;

    @GetMapping("/get-Course")
    public ResponseEntity<String > getCourse(){
        String response = kafkaService.getMessage();
        return new ResponseEntity<String >(response, HttpStatus.OK);
    }

}
