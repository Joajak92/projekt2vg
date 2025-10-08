package se.iths.joakim.projekt2vg;

public class Scanner implements UI {

    private java.util.Scanner scanner = new java.util.Scanner(System.in);

    @Override
    public String menu() {

        System.out.println("Välj ett alternativ mellan 1-4");
        System.out.println("1: Lägg till en produkt");
        System.out.println("2: Visa alla produkter");
        System.out.println("3: Visa information");
        System.out.println("4: Avsluta");

        return scanner.nextLine();
    }

    @Override
    public String prompt(String message) {
        return "";
    }

    @Override
    public void info(String message) {
        System.out.println(message);
    }
}
