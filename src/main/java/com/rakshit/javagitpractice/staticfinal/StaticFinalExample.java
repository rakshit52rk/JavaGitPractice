package com.rakshit.javagitpractice.staticfinal;

// Static and final keyword in java
public class StaticFinalExample {
    public static void main(String[] args) {
        final String section ;
       // section ="A";
        Student s1= new Student("raksht",23,52);
        Student s2= new Student("akshit",24,51);
      //  Student.college="GLBITM";
        System.out.println("NAME :" + s1.name+", AGE : "+ s1.age+", ROLL NUMBER :"+s1.rollNumber+ ", COLLEGE: "+ Student.college + ", SECTION: " + s1.section);
    System.out.println("NAME :" + s2.name+", AGE : "+ s2.age+", ROLL NUMBER :"+s2.rollNumber+ ", COLLEGE: "+ Student.college + ", SECTION: " + s2.section);
    }
}
class Student{
    String name;
    int age;
    int rollNumber;
    static String college;
    final String section ="A";
    Student(String name , int age, int rollNumber ) {
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
    }
       // this.college=college; we cannot fo this because college is declared a static
        static {
            college="GLBITM";     //static block is used assign static variables
    }
}
