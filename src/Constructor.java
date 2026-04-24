public class Constructor {
    public void main (String[] args){
        Student student1 = new Student("Patrick",34,1.5);
        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.gpa);
    }
    public class Student {
        String name="SpongeBob";
        int age;
        double gpa;
        Student(String n, int a, double g){
            this.name =n;
            this.age=a;
            this.gpa=g;
        }
    }
}

