package org.example.controller;

import org.example.service.MyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class MyController {
    private final MyService myService;

    @Autowired
    public MyController(MyService myService) {
        this.myService = myService;
    }

    public void pay() {
        System.out.println("HELLO FROM PAY IN CONTROLLER");
        System.out.println("SENDING THE RESPONSE TO THE CLIENT ...");
        myService.pay();
        System.out.println("Success, response is sent.");
    }
}
