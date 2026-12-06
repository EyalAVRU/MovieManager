import java.net.SecureCacheResponse;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cinema C1 = new Cinema();
        Movie m1 = new Movie("Star wars", 150, "Sci-Fi");
        Movie m2 = new Movie("Metrix", 100, "Sci-Fi");
        Movie m3 = new Movie("Scream", 110);
        Movie m4 = new Movie("Anigma", 140);

        C1.addMovie(m1);
        C1.addMovie(m2);
        C1.addMovie(m3);
        C1.addMovie(m4);
        C1.printMovies();
        C1.printMovies("Sci-Fi");
        System.out.println(C1.getAverageDuration());
        if(C1.findMovie("Scream") !=null){
            C1.findMovie("Scream").setDuration(-10);
        }
        System.out.println(m3.getDuration());

        C1.findMovie("Scream").setDuration(90);

        System.out.println(m3.getDuration());//בגלל שהמצביע למקום ביזכרון שלm3 הוא אותו מצביע לזיכרון כמו כשאנחנו מוצאים את הסרט עם השם הספציפי - כיm3 הוא הסרט עם אותו שם

        Screening sc1 = new Screening(m1, "13:50");
        Screening sc2 = new Screening(m1, "13:45", 12);
        Screening sc3 = new Screening(m1, "13:55");

        C1.addScreening(sc1);
        C1.addScreening(sc2);
        C1.addScreening(sc3);

        System.out.println(sc1.reserveSeat(1));
        System.out.println(sc1.reserveSeat(1));
        System.out.println(sc2.reserveSeat(1));
        System.out.println(sc1.reserveSeat(0));
        System.out.println(sc1.reserveSeat(100));

        if(C1.findScreening(sc1.getId()) !=null){
            System.out.println(C1.findScreening(sc1.getId()).toString());

        }
        sc1.getMovie().setDuration(160);
        System.out.println(sc3.getMovie().getDuration());

        C1.removeMovie(m1.getId());
        C1.findMovie(m1.getTitle());
        //System.out.println(sc1.getMovie()); הgarbage collector אינו מפנה מהזיכרון אובייקט אלא אם אין הפניה חיה אליו ולכן כל עוד יש הפניה לאובייקט הוא לא ימחק
        //System.out.println(sc3.getMovie());



    }
}