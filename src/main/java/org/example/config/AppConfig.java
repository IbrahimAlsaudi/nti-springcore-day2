package org.example.config;

import org.example.Main;
import org.example.annotation.BetterPayment;
import org.example.payment.FawryPaymentHandler;
import org.example.service.ExcludedService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
//@ComponentScan(basePackages = "org.example")
@ComponentScan(
        basePackageClasses = Main.class,
        includeFilters = @ComponentScan.Filter(
                type = FilterType.ANNOTATION,
                classes = BetterPayment.class
        ),
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = ExcludedService.class
        )
)
public class AppConfig {

    @Bean
    public FawryPaymentHandler fawryPaymentHandler() {
        return new FawryPaymentHandler();
    }
}
