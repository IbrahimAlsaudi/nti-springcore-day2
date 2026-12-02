package org.example.service;

import org.example.better_service.BetterPaymentService;
import org.example.repository.MyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MyService {
    @Autowired
    private MyRepo myRepo;

//    private FawryPaymentHandler fawryPaymentHandler;


    private final BetterPaymentService betterPaymentService;

//    @Autowired
//    public void setFawryPaymentHandler(FawryPaymentHandler fawryPaymentHandler) {
//        this.fawryPaymentHandler = fawryPaymentHandler;
//    }

    @Autowired
    public MyService(BetterPaymentService betterPaymentService) {
        this.betterPaymentService = betterPaymentService;
        System.out.println("---------------------");
        System.out.println("HELLOOO IM THE SERVICE AND I INJECTED THE REPO USING FIELD INJECTION, DONT DO IT");
        //Always printing null cuz the object isnt initialized yet
        System.out.println(myRepo);
    }

    public void pay() {
        myRepo.pay();
        betterPaymentService.pay();
//        fawryPaymentHandler.pay();
        System.out.println("Doing Some business logic in Service layer");
        System.out.println("No issues in the business logic, success.");
    }
}
