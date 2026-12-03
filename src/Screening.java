public class Screening {
    private final int id;
    private Movie movie;
    private String startTime;
    private Seat seats[];
    private static final int DEFAULT_CAPACITY=10;
    private static int nextID;

    public Screening(Movie movie,String startTime)
    {
         this(movie,startTime,DEFAULT_CAPACITY);
    }

    public Screening(Movie movie,String startTime,int capacity)
    {
        this.id=nextID++;
       this.movie=movie;
       this.startTime=startTime;
       this.seats=(capacity<=0)?( new Seat[DEFAULT_CAPACITY]):( new Seat[capacity]);
        for (int i = 0; i < seats.length; i++) {
            seats[i] = new Seat(i + 1);
        }
    }


    public int getId(){
        return id;}

    public String getStartTime(){
        return startTime;}
    public Movie getMovie(){
        return movie;
    }
    public boolean reserveSeat(int number){
        if (number < 1 || number > seats.length) {
            return false;
        }
        return seats[number - 1].reserve();
    }
    public boolean cancelReservation(int number){
        if (number < 1 || number > seats.length) {
            return false;
        }
        return seats[number - 1].cancelReservation();
    }
    public int getAvailableSeats(){
        int count=0;
        for(int i=0;i<seats.length;i++)
        {
            if(!seats[i].isReserved()) {
                count++;
            }
        }
        return count;
    }

    public boolean isFull()
    {
        return getAvailableSeats()==0;
    }

    public void printSeats(){
        for(int i=0;i<seats.length;i++)
        {
            System.out.println("number: " + seats[i].getNumber());
            System.out.println("reserved: " + seats[i].isReserved());
        }

    }

    public String toString() {
        return "id"+id+" | movie name"+movie.getTitle()+" | starting time"+startTime+" | num of available seats"+getAvailableSeats()+"/"+seats.length;
    }















}
