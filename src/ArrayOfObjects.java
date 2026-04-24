public class ArrayOfObjects {
    public void main(String[] args){
        Car car1 = new Car("Mustang","Red");
        Car car2 = new Car("Corvette","Blue");
        Car car3 = new Car("Panamero","Yellow");
        Car[] cars = {car1,car2,car3};
        for(int i =0;i<cars.length;i++){
            cars[i].drive();
        }
        for(Car car:cars)car.drive();
    }
    public class Car{
        String model;
        String color;
        Car(String model, String color){
            this.model = model;
            this.color = color;
        }
        void drive(){
            System.out.println("You drive your "+this.color+" "+this.model);
        }
    }
}
