package com.cvr;

public class FindFactorial {
    public long factorial(int n){
        if(n<0){
            throw new IllegalArgumentException("Number must not be negative");
        }
        if(n>20){
            throw new IllegalArgumentException("Number is too large");
        }
        long fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        return fact;
    }
}