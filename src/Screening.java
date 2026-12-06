public class Screening {
    private final int id;
    private Movie movie;
    private String startTime;
    private Seat[] seats;
    public static final int DEFAULT_CAPACITY = 10;//final מוגדר כמשתנה שלאחר שמגדירים אותו פעם אחת אי אפשר לגעת בו שוב וstatic הוא פשוט משתנה שאי אפשר לגשת אליו מחוץ למחלקה

    public Screening(Movie movie, String startTime, int capacity) {
        this.id = movie.getId();
        this.movie = movie;
        this.startTime = startTime;
        if (capacity > 0) {
            this.seats = new Seat[capacity];
            for (int i = 0; i < capacity; i++) {
                this.seats[i] = new Seat(i + 1, false);
            }
        } else {
            this.seats = new Seat[DEFAULT_CAPACITY];
        }

    }

    public Screening(Movie movie, String startTime){
        this(movie,startTime,DEFAULT_CAPACITY);

    }

    public String getStartTime(){
        return startTime;
    }
    public int getId(){
        return id;
    }
    public Movie getMovie(){
        return movie;
    }
    public boolean reserveSeat(int number){
        if(number >0 && number < seats.length){
            return seats[number].reserve();
        }
        return false;
    }
    public boolean cancelReservation(int number){
        if(number >0 && number < seats.length){
            return seats[number].cancelReservation();


        }
        return false;
    }

    int getAvailableSeats(){
        int sum = 0;
        for(int i = 1; i< seats.length;i++){
            if(!seats[i].isReserved()){
                sum++;
            }
        }
        return sum;
    }
    public boolean isFull(){
        if(getAvailableSeats() >0){
            return false;
        }
        return true;
    }
    public void printSeats(){
        for(int i = 1; i< seats.length;i++){
            System.out.println("Seat number " + i + " is not available?" + seats[i].isReserved());

        }
    }
    public String toString(){
        return "The id of the movie is " + id + ", his name is" +movie.getTitle() + ", the time that the movie starts in is" + startTime + ", and the number of available seats is " + getAvailableSeats();

    }


}
