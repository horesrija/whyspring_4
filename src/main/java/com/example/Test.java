package com.example;
public class Test
{
    static void main()
    {
        IO.println("HI");
        IO.println("-".repeat(40));
        Student s=new Student("Srija",1234,"konnagar");
        IO.println(s);
        IO.println("-".repeat(40));
        Student s2=new Student();
        s2.setName("Roohi");
        s2.setPhone(4321);
        s2.setAddress("kolkata");
        IO.println(s2.getName()+" "+s2.getAddress()+" "+s2.getPhone());


    }
}