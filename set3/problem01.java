

public class problem01{
    public class Person{
        private String name ;
        private int age ;
        
        Person(String name, int age ){
            super();
            this.name = name ;
            this.age = age ;
            IO.println("person constructor executed ");
        }

        void display(){
            IO.println("name: " + name );
            IO.println("age: " + age );
        }

    }
    class Employee extends Person{
        private String employeeId ;
        private double salary ;

        Employee(String name , int age , String employeeId , double salary ){
            super(name,age);
            this.employeeId = employeeId ;
            this.salary = salary ;
            IO.println("employee constructor executed ");
        }
        @Override
        void display(){
            super.display();
            IO.println("employee ID: " + employeeId);
            IO.println("salery: " + salary );
        }

    }
    class Develepor extends Employee{
        private String programmingLang ;
        private String projectname ;

        public Develepor(String name ,int age , String employeeId,double salary , String programminglang , String projectname) {
            super(name,age,employeeId,salary);
            this.programmingLang = programminglang ;
            this.projectname = projectname ;
            IO.println("Developer constructor executed ");
        }
        @Override
        void display(){
            super.display();
            IO.println("programming lang: " + programmingLang);
            IO.println("project name " + projectname );
        }
       
    }  
     void main() {
            Develepor developer = new Develepor("MAdhav",25,"007",100000,"java","alpha");
            developer.display();
        }


}