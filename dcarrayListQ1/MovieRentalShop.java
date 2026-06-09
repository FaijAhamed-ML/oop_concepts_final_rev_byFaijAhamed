package dcarrayListQ1;

import java.util.ArrayList;
import java.util.Scanner;

public class MovieRentalShop {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Movie> catalog= new ArrayList<>();

        while (true){
        System.out.println("Enter the number of movies you want to rent:");
        System.out.print("Enter the Movie's id: ");
        String id = sc.next();
        if (id.equals("S")){
            break;
        }
        System.out.print("Enter the Movie's name: ");
        String name = sc.next();
        System.out.println("enter the Movie's rental Price: ");
        double price = sc.nextDouble();

        Movie movie = new Movie(id,price,name);

        catalog.add(movie);
        }

        System.out.println("\nEnter the Movie ID: ");
        String movieId = sc.next();

        boolean found = false;
        for(Movie m:catalog){
            if (m.getMovieId().equals(movieId)){
                catalog.remove(m);
                System.out.println("Movie removed successfully");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Movie ID not found. No movie removed.");
        }

        System.out.println(" total number of movies currently in the catalog: "+catalog.size());
        int i=0;
        for(Movie m:catalog){
            if (!m.getMovieId().equals(movieId)){
                i++;
                System.out.println("\nMovie "+i+"'s details: ");
                m.displayDetails();
            }
        }



    }
}
