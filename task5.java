class Person {

    String name;
    int age;

    Person(String name,int age){
        this.name=name;
        this.age=age;
    }

    void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
    }
}


class Student extends Person {

    String course;

    Student(String name,int age,String course){
        super(name,age);
        this.course=course;
    }

    void show(){
        display();
        System.out.println("Course: "+course);
    }
}


class Faculty extends Person {

    String subject;

    Faculty(String name,int age,String subject){
        super(name,age);
        this.subject=subject;
    }

    void show(){
        display();
        System.out.println("Subject: "+subject);
    }
}


class Admin extends Person {

    String department;

    Admin(String name,int age,String department){
        super(name,age);
        this.department=department;
    }

    void show(){
        display();
        System.out.println("Department: "+department);
    }
}


public class task5 {
    public static void main(String[] args){

        Student s=new Student("Sam",20,"CS");
        Faculty f=new Faculty("Dr. Smith",45,"Java");
        Admin a=new Admin("Alex",35,"HR");

        s.show();
        f.show();
        a.show();
    }
}