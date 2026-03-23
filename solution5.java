import java.util.*;

class Movie {
    String movieName;
    String company;
    String genre;
    int budget;
    Movie(String movieName, String company, String genre, int budget) {
        this.movieName = movieName;
        this.company = company;
        this.genre = genre;
        this.budget = budget;
    }
    public String getMovieName() {
        return movieName;
    }
    public String getCompany() {
        return company;
    }
    public String getGenre() {
        return genre;
    }
    public int getBudget() {
        return budget;
    }
}
public class solution5 {
    public static Movie[] getMovieByGenre(Movie arr[], String genre) {
        Movie newarr[] = new Movie[0];
        for(Movie movie : arr) {
            if(movie.getGenre().equalsIgnoreCase(genre)) {
                newarr = Arrays.copyOf(newarr, newarr.length + 1);
                newarr[newarr.length - 1] = movie;
            }
        }
        return newarr;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        Movie arr[] = new Movie[4];
        for(int i = 0; i < 4; i++) {
            String movieName = sc.nextLine();
            String company = sc.nextLine();
            String genre = sc.nextLine();
            int budget = sc.nextInt();
            sc.nextLine(); // Consume the newline character
            arr[i] = new Movie(movieName, company, genre, budget);
        }
        String genre = sc.nextLine();
        Movie result[] = getMovieByGenre(arr, genre);
        for (Movie movie : result) {
            if(movie.getBudget() > 80000000) {
                System.out.println("High Budget Movie");
            }else{
                System.out.println("Low Budget Movie");
            }
        }

        sc.close();
    }
}
