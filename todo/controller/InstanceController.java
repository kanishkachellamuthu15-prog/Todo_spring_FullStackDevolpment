package com.example.todo.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class InstanceController {
    @Value("$(app.instance-id:LOCAL)")
    private String instanceId;
    @GetMapping("/instance")
    public String getInstanceId() {
        return "Request handled by : " + instanceId;
    }
}

    

