package se.iths.joakim.projekt2vg;

import java.util.Scanner;

public class ScannerUI implements UI {

    private Scanner scanner = new Scanner(System.in);

    @Override
    public String menu() {

        info("Välj ett alternativ mellan 1-4");
        info("1: Lägg till en produkt");
        info("2: Visa alla produkter");
        info("3: Visa information");
        info("4: Avsluta");
        info("Val: ");

        return scanner.nextLine();
    }

    @Override
    public String prompt(String message) {
        System.out.println(message);
        return scanner.nextLine();
    }

    @Override
    public void info(String message) {
        System.out.println(message);
    }

    public Computer createComputer() {
        info("Du vill lägga till en dator, vänligen skriv följande info:");
        String articleNumber = prompt("Artikelnummer: ");
        String title = prompt("Titel: ");
        String price = prompt("Pris: ");
        String description = prompt("Beskrivning: ");

        return new Computer(articleNumber, title, price, description);
    }

    public Phone createPhone() {
        info("Du vill lägga till en telefon, vänligen skriv följande info:");
        String articleNumber = prompt("Artikelnummer: ");
        String title = prompt("Titel: ");
        String price = prompt("Pris: ");
        String description = prompt("Beskrivning: ");

        return new Phone(articleNumber, title, price, description);
    }

    public Television createTelevision() {
        info("Du vill lägga till en TV, vänligen skriv följande info:");
        String articleNumber = prompt("Artikelnummer: ");
        String title = prompt("Titel: ");
        String price = prompt("Pris: ");
        String description = prompt("Beskrivning: ");

        return new Television(articleNumber, title, price, description);
    }

}
