public class Movie {
    private int duration;//screening וmovie מקיימים קשר של צבירה משום שסרט אינו שייך באופן בלעדי להקרנה אחת והוא יכול להיות בכמה במקביל
    private String title;
    private int counter = 0;
    final int id = counter++;
    private String genre;

    Movie( String title, int duration){
        this.title = title;
        if(duration >=0){
            this.duration = duration;
        }
        else this.duration=90;
        this.genre = "UNKNOWN";

    }
    Movie(String title, int duration, String genre){
        this.title = title;
        if(duration >=0){
            this.duration = duration;
        }
        else this.duration=90;

        this.genre = genre;
    }
    public String getTitle(){
        return title;
    }
    public int getDuration(){
        return duration;
    }
    public String getGenre(){
        return genre;
    }
    public void setDuration(int dur){
        if(dur >=0){
            this.duration = dur;
        }

    }
    public int getId(){
        return id;
    }

    public String toString(){
        return "The movie's name is: " + title + ", his duration is: " + duration + ", and his genre is: "+ genre;
    }

}

