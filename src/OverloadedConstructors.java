public class OverloadedConstructors {
    public void main (String[] args){
        User user1 = new User("Spongebob");
        User user2 = new User("Patrick","PStar100@lol.com");
        User user3 = new User("diva","div@wka.com",67);
    }
    public class User{
        String username;
        String email;
        int age;
        User(String username){
            this.username = username;
            this.email = "Not provided";
            this.age = -1;
        }
        User(String username,String email){
            this.username = username;
            this.email = email;
            this.age = -1;
        }
        User(String username,String email,int age){
            this.username = username;
            this.email = email;
            this.age = age;
        }
        User(){
            this.username="Guest";
            this.email="Not provided";
            this.age = 0;
        }
    }

}
