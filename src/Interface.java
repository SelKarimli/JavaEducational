public class Interface {
    public void main(String[] args){
        Rabbit r =new Rabbit();
        Hawk hawk = new Hawk();
        r.flee();
        hawk.hunt();
        Fish fish =new Fish();
        fish.flee();
        fish.hunt();
    }
    public interface Prey{
        void flee();
    }
    public interface Predator{
        void hunt();
    }
    public class Rabbit implements Prey{
        @Override
        public void flee(){
            System.out.println("the rabbit is running away");
        }
    }
    public class Fish implements Predator,Prey{
        @Override
        public void flee(){
            System.out.println("the fish is swimming away");
        }
        @Override
        public void hunt(){
            System.out.println("The fish is hunting");
        }
    }
    public class Hawk implements Predator{
        @Override
        public void hunt(){
            System.out.println("Hawk is hunting");
        }
    }
}
