public class Substrings {
    public static void main(String[] args){
        String email = "bro123@gmail.com";
        String username = email.substring(0,6);
        System.out.println(username);
        String domain = email.substring(7,16);
        System.out.println(domain);
        //or if you want it to work with any email
        username=email.substring(0, email.indexOf("@"));
        domain=email.substring(email.indexOf("@")+1,email.length());
        System.out.println(username);
        System.out.println(domain);
    }
}
