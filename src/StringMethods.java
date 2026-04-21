public class StringMethods {
    public static void main(String[] args){
        String name = "  Bro Code  ";
        int length=name.length();
        System.out.println(length);
        char letter = name.charAt(0);
        System.out.println(letter);
        int index = name.indexOf(" ");
        System.out.println(index);
        int lastIndex = name.lastIndexOf("o");
        System.out.println(lastIndex);
        name=name.toUpperCase();
        System.out.println(name);
        name=name.toLowerCase();
        System.out.println(name);
        name=name.trim();
        System.out.println(name);
        name=name.replace("o","a");
        System.out.println(name);
        System.out.println(name.isEmpty());
        System.out.println(name.contains(" "));
        if(name.equals("password"))
            System.out.println("your name cant be password");
    }
}
