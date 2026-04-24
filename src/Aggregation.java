public class Aggregation {
    public void main(String[] args){
        Book book1 = new Book("The flelow of the rings",423);
        Book book2 = new Book("kitab1",100);
        Book[] books = {book1,book2};
        System.out.println(books[0].displayInfo());
        Library library = new Library("Marie Curie Library",1923, books);
        library.displayInfo();
    }
    public class Book{
        String title;
        int pages;
        Book (String title, int pages){
            this.title=title;
            this.pages=pages;
        }
        String displayInfo(){
            return this.title+" ("+this.pages+" pages)";
        }
    }
    public class Library{
        String name;
        int year;
        Book[] books;
        Library(String name, int year, Book[] books){
            this.name=name;
            this.year=year;
            this.books = books;
        }
        void displayInfo(){
            System.out.println("The "+this.year+" "+this.name);
            System.out.println("Books Available:");
            for (Book book :books){
                System.out.println(book.displayInfo());
            }
        }
    }
}
