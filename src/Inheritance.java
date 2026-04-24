public class Inheritance {
    public void main(String[] args){

    }
    public class Animal{
        boolean isAlive;
        Animal(){
            isAlive=true;
        }
        void eat(){
            System.out.println("the animal is eating");
        }
    }
    public class Dog extends Animal{}
    public class Cat extends Animal{}
}
