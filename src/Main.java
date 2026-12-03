//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Cinema cinema = new Cinema("MESSING Cinema");
    Movie movie1 = new Movie("messing begins", 148, Movie.Genre.ACTION);
    Movie movie2 = new Movie("messing against superman", 175, Movie.Genre.DRAMA);
    Movie movie3 = new Movie("messing the dark knight", 113, Movie.Genre.COMEDY);
    Movie movie4 = new Movie("the messing show ", 100);
    cinema.addMovie(movie1);
    cinema.addMovie(movie2);
    cinema.addMovie(movie3);
    cinema.addMovie(movie4);

    System.out.println("all movies");
    cinema.printMovies();

    System.out.println("\ncomdey movies");
    cinema.printMovies(Movie.Genre.COMEDY);

    System.out.println("\n ave duration: " + cinema.getAverageDuration());

    Movie found = cinema.findMovie("messing begins");
    if (found != null) {
        found.setDuration(152);
        System.out.println("\n update");
        System.out.println(found);
    }

    if (found != null) {
        int beforeNegative = found.getDuration();
        found.setDuration(-20);
        System.out.println("\nduration before: " + beforeNegative);
        System.out.println("duration after" + found.getDuration());
    }

    movie2.setDuration(123);
    Movie fromCinema = cinema.findMovie("messing against superman");
    System.out.println("orignal: " + movie2);
    System.out.println("in cinema:" + fromCinema);
    // שינוי הסרט דרך המתשנה משנה משפיע גם על האוביקט השמור בקולנוע מכיוון ששניהם מצביעים על אותו מקום בזיכרון

Screening screening1=new Screening(movie1,"19:00");
Screening screening2=new Screening(movie1,"21:00",7);
cinema.addScreening(screening1);
cinema.addScreening(screening2);
System.out.println("first try" +screening1.reserveSeat(1));
System.out.println("failed:" +screening1.reserveSeat(1));
System.out.println("succses" +screening2.reserveSeat(1));

    System.out.println("first try" +screening1.reserveSeat(0));
    System.out.println("failed:" +screening1.cancelReservation(1));
    System.out.println("succses" +screening2.reserveSeat(1));
    System.out.println("num of available seats" +screening1.getAvailableSeats());

  Screening temp= cinema.findScreening(screening1.getId());
  System.out.println(temp);
  screening1.getMovie().setDuration(100);
    System.out.println("changed" +(screening2.getMovie().getDuration()==screening1.getMovie().getDuration()));
    System.out.println("changed" +(cinema.findMovie(screening1.getMovie().getTitle()).getDuration()==screening1.getMovie().getDuration()));
    cinema.removeMovie(screening1.getMovie().getId());
    System.out.println("removed" +(cinema.findMovie(screening1.getMovie().getTitle())==null));
    System.out.println("can get to movie" +screening1.getMovie()!=null);
    System.out.println("can get to movie" +screening2.getMovie()!=null);

}
//איזה סוג קשר מתקיים בין Screening ל-Movie? הסבירו מדוע אותו סרט יכול להיות משותף למספר הקרנות.
//ההקרנה לא יוצרת סרט חדש היא רק שומרת מצביע לסרט שכבר קיים. אם שתי הקרנות מקבלות את movie1, שתיהן מצביעות על אותו  מקום בזכרון. לכן שינוי בסרט דרך הקרנה אחת נראה גם בהקרנה השנייה.

//איזה סוג קשר מתקיים בין Screening ל-Seat? הסבירו מדוע הזמנת מקום בהקרנה אחת אינה משפיעה על מקום בעל אותו מספר בהקרנה אחרת.
//כל הקרנה יוצרת את המקומות שלה בעצמה בבנאי שלה. לכל הקרנה יש מקומות משלה ובגלל זה  מקום 1 בהקרנה אחת הוא לא אותו מקום כמו מקום 1 בהקרנה אחרת. כשמזמינים אחד מהם, השני לא משתנה.

//לאחר הסרת סרט ממערך הסרטים, האם האובייקט עצמו בהכרח מועמד לפינוי על ידי ה-Garbage Collector? אילו הפניות יכולות להשאיר אותו נגיש?
// הפעולה רק מוציאה את הסרט מהמערך, היא לא מוחקת אותו. הסרט עדיין קיים כי ההקרנות ממשיכות להחזיק אותו וגם המשתנה  בmain

//מה ההבדל בין הגדרת שדה מזהה כ-final לבין הגדרת מונה מזהים כ-static?
// final - .לכל סרט יש מספר שלא משתנה
//static - הוא משתנה משותף לכל הסרטים והוא סופר כמה סרטים יש וככה כל סרט מקבל מספר משלו
