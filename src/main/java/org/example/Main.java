package org.example;

import org.example.config.AppConfig;
import org.example.controller.MyController;
import org.example.payment.FawryPaymentHandler;
import org.example.repository.MyRepo;
import org.example.service.ExcludedService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        MyController c = context.getBean(MyController.class);
        c.pay();

        System.out.println(context.getBean(MyRepo.class));

        FawryPaymentHandler fawryPaymentHandler = context.getBean(FawryPaymentHandler.class);
        System.out.println(fawryPaymentHandler);


        //It will throw NoSuchBeanDefinitionException because this bean is Excluded
        // Comment it if you want to test any other scenarios ;)
        System.out.println(context.getBean(ExcludedService.class));

    }
}
