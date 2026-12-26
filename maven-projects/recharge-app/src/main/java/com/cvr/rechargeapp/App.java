package com.cvr.rechargeapp;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.cvr.rechargeapp.config.AppConfig;
import java.text.Annotation;
import com.cvr.rechargeapp.service.RechargeService;
import com.cvr.rechargeapp.model.Customer;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
      try(AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class)) {
    RechargeService service=context.getBean(RechargeService.class);
    System.out.println(service.recharge("jio",new Customer("customer-1","1234567890"),100));
    System.out.println(service.recharge("airtel",new Customer("customer-2","0987654321"),200));
    }
    }
}
