package com.cvr.rechargeapp.operator;
import org.springframework.stereotype.Component;
@Component("vi")
public class ViOperator implements Operator{
    public ViOperator(){
        System.out.println("ViOperator created");
    }
    @Override
    public String recharge(String mobile,int amount){
        return "Vi recharged of"+amount+" for mobile:"+mobile;

    }
    
}
