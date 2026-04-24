public class ToString {
    public void main(String[] args){
        Car car = new Car("Mustang",2025);
        System.out.println(car);//memory address
        System.out.println(car.toString());
    }
    public class Car{
        String make;
        int year;
        Car(String make,int year){this.make=make;this.year=year;}
        @Override
        public String toString(){
            return this.make + " "+ this.year;
        }
    }
}
