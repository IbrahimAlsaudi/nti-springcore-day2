package org.example.repository;

import org.springframework.stereotype.Repository;

@Repository
public class MyRepo {

    public MyRepo() {
        System.out.println("---------------------");
        System.out.println("HELLOOO IM THE REPOSITORY CONSTRUCTOR");
        System.out.println("---------------------");
    }

    public void pay() {
        System.out.println("pay method from MyRepo");
        System.out.println("Getting the Needed Data From database...");
        System.out.println("Pay method finished in Repository layer, Success.");
    }
}
