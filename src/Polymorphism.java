public class Polymorphism {
    public void main(String[] args){
        Car car = new Car();
        Bike bike = new Bike();
        Boat boat = new Boat();
        car.go();
        bike.go();
        boat.go();
        Vehicle[] vehicles={car,bike,boat};
        for (Vehicle vehicle:vehicles)vehicle.go();
    }
    public abstract class Vehicle{
     abstract void go();
    }
    public class Car extends Vehicle{
        @Override
        void go(){
            System.out.println("Ticking away the moments that make up a dull day");
        }
    }
    public class Bike extends Vehicle{
        @Override
        void go(){
            System.out.println("Sticking around in a piece of ground of your hometown");
        }
    }
    public class Boat extends Vehicle{
        @Override
        void go(){
            System.out.println("Waiting for someone or something to show you the way");
        }
    }
}
