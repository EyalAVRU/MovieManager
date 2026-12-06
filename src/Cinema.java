import java.security.spec.RSAOtherPrimeInfo;

public class Cinema {
    private String cinemaName;
    private Movie movies[] = new Movie[10];
    private Screening screenings[] = new Screening[20];
    public boolean addMovie(Movie movie){
        if(movie == null){
            return false;
        }
        for(int i = 0; i<10; i++){
            if(movies[i] == null){
                movies[i] = movie;
                return true;

            }
        }
        return false;
    }
    public Movie findMovie(String title){
        if(title == null){
            return null;
        }
        for(int i = 0; i< movies.length; i++){
            if(movies[i].getTitle().equalsIgnoreCase(title))
                return movies[i];
        }
        return null;
    }
    void printMovies(){
        int i = 0;
        while(movies[i] != null){
            System.out.println(movies[i].toString());
            i++;
        }
    }
    void printMovies(String genre){
        int i = 0;
        while(movies[i] != null){
            if(movies[i].getGenre().equalsIgnoreCase(genre)){
                System.out.println(movies[i].toString());
            }
            i++;
        }
    }
    public double getAverageDuration(){
        int i = 0;
        int sum = 0;
        while(movies[i] !=null){
            sum += movies[i].getDuration();
            i++;
        }
        return sum/i;
    }
    boolean addScreening(Screening screening1){
        boolean MovieInside1 = false;
        for(int i = 0; i<screenings.length; i++){
            if( screenings[i] !=null &&screenings[i].getId() ==screening1.getId() ){
                return false;
            }
        }
        for(int i = 0; i< movies.length; i++){
            if(movies[i] == screening1.getMovie()){
                MovieInside1 = true;
            }
        }
        if(MovieInside1){
            for(int i = 0; i<screenings.length; i++){
                if(screenings[i] == null){
                    screenings[i] = screening1;
                    return true;
                }
            }
        }
        return false;

    }
    public Screening findScreening(int id){
        for(int i = 0; i< screenings.length;i++){
            if(screenings[i] !=null&&screenings[i].getId() == id){
                return screenings[i];
            }
        }
        return null;
    }
    public void printScreenings(){
        for(int i = 0; i< screenings.length;i++){
            System.out.println(screenings[i].toString());
        }
    }
    void printScreenings(Movie movie){
        for(int i = 0; i< screenings.length;i++){
            if(screenings[i].getMovie() == movie){
                System.out.println(screenings[i].toString());
            }
        }
    }
    public boolean removeMovie(int id){
        for(int i =0; i< movies.length;i++){
            if(movies[i].getId() == id){
                movies[i] =null;
                return true;
            }
        }
        return false;
    }
}

