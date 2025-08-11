class Animal{
    String name;
    String type;
    public Animal (String name, String type){
        this.name = name;
        this.type = type;
    }
    public String returnInfo(){
        return "Это " + type + " по имени " + name + ".";
    }
}
class Book{
    String title;
    String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}
class Library {
    private Book[] books = new Book[10];

    public void addBook(String title, String author) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) {
                books[i] = new Book(title, author);
                System.out.println("Книга добавлена!");
                return;
            }
        }
    }

    public void getBooks() {
        for (int i = 0; i < books.length; i++) {
            if (books[i] != null) {
                System.out.println("Автор книги: " + books[i].author + ", название: " + books[i].title + ".");
                System.out.println();
            }
        }
    }
    public String searchBook(String title){
        for (Book i: books) {
            if (i != null && i.title == title){
                return "Книга " + title + " найдена.";
            }
        }
        return "Книга " + title + " не найдена.";
    }
    public void printAuthorByTitle(String title){
        for (Book i: books) {
            if (i != null && i.title == title){
                System.out.println("Автор книги " + title + " - " + i.author + ".");
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("Подзадание 1");
        Animal animal = new Animal("Мурка", "кошка");
        System.out.println(animal.returnInfo());
        System.out.println();
        System.out.println("Подзадание 2");
        Library library = new Library();
        library.addBook("Сборник сказок", "А. С. Пушкин");
        library.addBook("Робинзон Крузо", "Д. Дефо");
        library.getBooks();
        System.out.println(library.searchBook("Сказки о животных"));
        System.out.println();
        System.out.println("Подзадание 3");
        library.printAuthorByTitle("Сборник сказок");
    }
}