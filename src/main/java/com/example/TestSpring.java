package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestSpring {
    static void main(String[] args)
    {
        IO.println("Using Spring");
        ApplicationContext context= new ClassPathXmlApplicationContext( "boot.xml");
        IO.println("core spring container"+context);
        Object o1=context.getBean("a");
        Student ss=(Student)o1;
        IO.println(ss.getName()+""+ss.getPhone()+""+ss.getAddress());
        IO.println("---------------------------------------");
        Student god=(Student) context.getBean("b");
        IO.println(god.getName()+""+god.getPhone()+""+god.getAddress());

    }
}
