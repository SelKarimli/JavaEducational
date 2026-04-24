import java.util.ArrayList;

public class generics {
    public void main(String[] args){
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("apple");
        fruits.add("orange");
        fruits.add("banana");
        Box<String> box = new Box<>();
        Box<Integer> box1 = new Box<>();
        box.setItem("banana");
        System.out.println(box.getItem());
        box1.setItem(12);
        System.out.println(box1.getItem());
        Product<String,Double> product = new Product<String,Double>("apple",12.0);
        System.out.println(product.getItem()+product.getPrice());
    }
    public class Box<T>{
        T item;
        public void setItem(T item){this.item=item;}
        public T getItem(){return this.item;}
    }
    public class Product<T,U>{
        T item;
        U price;
        Product(T item, U price){
            this.item=item;
            this.price=price;
        }
        public T getItem(){
            return this.item;
        }
        public U getPrice(){
            return this.price;
        }
    }
}
