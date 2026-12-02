public class Robot {
    // gi robotten 4 attributter: name, batteryLevel, distancetoPark og botType
    private String name;
    private double batteryLevel;
    private int distanceToPark;
    private String botType;

    public Robot(String name, double batteryLevel, int distanceToPark, String botType) {
        this.name = name;
        this.batteryLevel = batteryLevel;
        this.distanceToPark = distanceToPark;
        this.botType = botType;
    }

    public String reportStatus() {
        // Metode for å rapportere statusen til robotten

        // Endre metoden slik at den retunerer en tekst streng som forklarer statusen til roboten
        // eksempel: Dette er bot Dancatron 4000 av type B-Bot.
        // Denne enheten har 80.0 batterikapasitet igjen og bor 1500 meter fra parken.
        return "Dette er bot " + name + " av type " + botType + ". "
                + "Denne enheten har " + batteryLevel + " batterikapasitet igjen og bor "
                + distanceToPark + " meter fra parken.";
    }

    public boolean canWalkToThePark(World world) {
        // Metode for å sjekke om roboten kan gå til parken basert på omgivelsene

        // System.out.println(navn + " sjekker om det er mulig å gå til parken...");

        // Sjekk om det regner
        if (world.getIsRaining()) {
            System.out.println(name + " kan ikke gå til parken fordi det regner. ");
            return false;
        }

        // Sjekk om det er søndag.
        if (!world.isSunday()) {
            System.out.println(name + " kan ikke gå til parken fordi ikke er søndag.");
            return false;
        }

        // Sjekk batteri: 1% per 100 meter
        if (batteryLevel < distanceToPark / 100.0) {
            System.out.println(name + " har for lite batteri til å gå til parken. ");

            return false;
        }

        System.out.println(name + " kan gå til parken!");
        return true;
    }

    // lag en metode som heter canDanceAtClub, som sjekker om boten kan være med på danseklubben
    // bottypen må være av type B-Bot (hint .equals)
    // En bot trenger minimum 50% batterikapasitet for å være med
    // Det kan ikke være mandag. Da er danseklubben stengt.
    public boolean canDanceAtClub(World world) {
        System.out.println(name + " sjekker om det er mulig å gå på danseklubben...");
        // Må være B-Bot
        if (!botType.equals("B-Bot")) {
            System.out.println(name + " kan ikke danse fordi den ikke er en B-Bot.");
            return false;
        }
        // Trenger minst 50% batteri
        if (batteryLevel < 50) {
            System.out.println(name + " har for lite batteri til å danse.");
            return false;
        }
        // Stengt på mandager
        if (world.getDay() % 7 == 1) {
            System.out.println(name + " kan ikke danse fordi danseklubben er stengt på mandager.");
            return false;
        }
        System.out.println(name + " kan gå på danseklubben !");
        return true;

    }
}
