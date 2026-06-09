package dcarrayListQ1;

public class Movie {
    private String movieId;
    private String title;
    private double rentalPricePerDay;
    public Movie(){
        this.movieId = "";
        this.title = "";
        this.rentalPricePerDay = 0;
    }

    public Movie(String movieId, double rentalPricePerDay, String title) {
        this.movieId = movieId;
        this.rentalPricePerDay = rentalPricePerDay;
        this.title = title;
    }

    public void displayDetails(){
        System.out.println("Movie ID: " + this.movieId);
        System.out.println("Title: " + this.title);
        System.out.println("Rental Price Per Day: " + this.rentalPricePerDay);
    }
    public String getMovieId() {
        return movieId;
    }

}
