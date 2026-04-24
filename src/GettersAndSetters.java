public class GettersAndSetters {
    public void main (String[] args){
        Car car = new Car("Charger","Yellow",10000);
        car.setColor("Leblebi renginde");
        car.setPrice(50000);
        System.out.println(car.getModel() + " " + car.getColor() + " "+ car.getPrice());
    }
    public class Car{
        private final String model;
        private String color;
        private int price;
        Car(String model, String color, int price){
            this.model=model;
            this.color=color;
            this.price=price;
        }
        String getModel(){
            return this.model;
        }
        String getColor(){
            return this.color;
        }
        String getPrice(){
            return "$" + this.price;
        }
        //model cant change but a color and price can
        void setColor(String color){
            this.color = color;
        }
        void setPrice(int price){
            this.price = price;
        }
    }
}
