package com.cvr.rechargeapp.service;

import java.util.TreeMap;
import java.util.Map;
import com.cvr.rechargeapp.operator.Operator;
import com.cvr.rechargeapp.model.Customer;
import org.springframework.stereotype.Service;

@Service
public class RechargeService {
    private Map<String, Operator> operators;
    RechargeService(Map<String, Operator> operators){
        this.operators=new TreeMap<>(operators);
        System.out.println("Recharge service initialized with operators: " + this.operators.keySet());
    }
   public String recharge(String operatorName,Customer customer,int amount){
        Operator operator=operators.get(operatorName);
        if(operator==null){
            throw new IllegalArgumentException("Operator not found: " + operatorName);
        }
        return operator.recharge(customer.getName(), amount);
    }


}
