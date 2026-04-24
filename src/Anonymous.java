public class Anonymous {
    public void main(String[] args){
        Dog dog =new Dog();
        Dog dog2 = new Dog(){
            @Override
            public void speak(){
            System.out.println("Scooby doo says ruh ruh");
        }};
        dog.speak();
        dog2.speak();
    }
    public class Dog{
        public void speak(){
            System.out.println("the dog goes woof");
        }
    }

}
