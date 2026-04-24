public class Object {
    public static void main(String[] args){
        Car car = new Car();
        System.out.println(car);//gives the memory address
        System.out.println(car.model);
        car.start();
        car.stop();
    }
    public static class Car{
        String make = "Ford";
        String model = "Mustang";
        int year = 2025;
        double price = 68000;
        boolean isRunning = false;
        void start(){
            System.out.println("You started the engine");
            isRunning = true;
        }
        void stop(){
            System.out.println("You stopped the engine");
            isRunning = false;
        }
    }
}
