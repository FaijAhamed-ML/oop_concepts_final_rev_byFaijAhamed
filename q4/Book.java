package finalmodeloncourseweb.q4;

public class Book {
    private String title;
    private String ISBN;

    public String getTitle() {
        return title;
    }

    public String getISBN() {
        return ISBN;
    }


    public Book(String title, String ISBN) {
        this.title = title;
        this.ISBN = ISBN;
    }
    public void displayDetails(){
        System.out.println("Title: " + title);
        System.out.println("ISBN: " + ISBN);
    }
}
