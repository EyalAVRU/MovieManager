public class Seat {
    private final int number;//screening וseat מקיימים קשר של הכלה בגלל שאם מוחקים את ההקרנה אז המקומות נמחקים אוטומטית
    private boolean reserved;
    public Seat(int number, boolean reserved){
            this.number = number;
    }
    public int getNumber(){
        return number;
    }
    public boolean isReserved(){
        return reserved;
    }
    public boolean reserve(){
      if(reserved)
          return false;
      reserved=true;
      return true;
    }
    public boolean cancelReservation()
    {
        if(!reserved)
            return false;
        else {
            reserved = false;
            return true;
        }
    }

}
