package org.rambabu.springcore;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class BeanConfigurationXML {
    public static void main(String[] args) {
        ApplicationContext container = new FileSystemXmlApplicationContext("C:\\Users\\ramba\\intellij_workspace\\SpringApplication\\spring.xml");

        Product product = (Product) container.getBean("product1");
        System.out.println(product);

        Cart cart = (Cart) container.getBean("cart1");
        System.out.println(cart);

        Address address = (Address) container.getBean("address1");
        System.out.println(address);

        Order order = (Order) container.getBean("order1");
        System.out.println(order);
    }
}
