package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   public static void main(String[] args) {
       ClassPathXmlApplicationContext context =
               new ClassPathXmlApplicationContext("applicationContext.xml");

       Account account = (Account) context.getBean("acc");
        System.out.println("Account Number: " + account.getAccNum());
        System.out.println("Account Holder Name: " + account.getAccHolderName());
        System.out.println("Balance: " + account.getAccBalance());
    }
}
