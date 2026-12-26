package com.example.SpringBootDemoApplication;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    /*
    @Value("${payment-property.type:Razorpay}")
    private String type;

    @Value("${payment-property.retry-count:3}")
    private int retryCount;

//    public PaymentGateway(@Value("${paymentGateway.retryCount:3}")String type ,     @Value("${paymentGateway.retryCount:3}")
//    int retryCount){
//        this.type=type;
//        this.retryCount=retryCount;
//    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }

    public void print(){

        System.out.println(getType());
        System.out.println(getRetryCount());
    }
    */



    private  PaymentProperties paymentProperties;

    public  PaymentGateway(PaymentProperties paymentProperties){
        this.paymentProperties=paymentProperties;
    }

    public String getType() {
        return paymentProperties.getType();
    }

    public int getRetryCount() {
        return paymentProperties.getRetryCount();
    }

    public boolean isEnabled() {
        return paymentProperties.isEnabled();
    }

    public int getTimeout() {
        return paymentProperties.getTimeout();
    }


    public void print(){
        System.out.println(getType());
        System.out.println(getRetryCount());
        System.out.println(isEnabled());
        System.out.println(getTimeout());
    }
}
