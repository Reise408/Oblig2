public class Main {
    public static void main(String[] args) {
        // Oppretter en Verden-objekt (omgivelsene)
        World todaysWorld = new World(126, false);
        Robot robot1 = new Robot( "Dancatron 4000" , 80.0 ,1500,"B-Bot");
        Robot robot2 = new Robot( "Spark-E" , 30.0, 2500, "Toaster");

        System.out.println( robot1.reportStatus());
        System.out.println( robot2.reportStatus());

        robot1.canDanceAtClub(todaysWorld);
        robot2.canDanceAtClub(todaysWorld);

        robot1.canWalkToThePark(todaysWorld);
        robot2.canWalkToThePark(todaysWorld);

        // Opprett to Robot-objekter
        // med navn, f.eks. Dancatron 4000 og Spark-E
        // med botType "B-Bot" og "Toaster"
        // med forskjellig batterinivå
        // med forskjellig avstand til parken
        // print ut statusen til begge robottene

        // Sjekk om robotene kan gå til danseklubben
        // Sjekk om robotene kan gå til parken
    }
}
