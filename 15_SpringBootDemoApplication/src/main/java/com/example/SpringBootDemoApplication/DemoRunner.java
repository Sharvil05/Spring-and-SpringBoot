package com.example.SpringBootDemoApplication;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope
public class DemoRunner implements ApplicationRunner  /*CommandLineRunner*/{
    PaymentGateway paymentGateway;

    public DemoRunner(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    @Override
    public void run(ApplicationArguments args)throws Exception{

        paymentGateway.print();

    }

    /*
    @Override
    public void run(String... args) throws Exception {
        paymentGateway.print();
    }
     */
}
