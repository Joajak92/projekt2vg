package se.iths.joakim.projekt2vg;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Main {


    public static void main(String[] args) throws IOException {

        Path file = Path.of("products.txt");

        ScannerUI ui = new ScannerUI();

        boolean isRunning = true;

        while (isRunning) {
            String choice = ui.menu();

            switch (choice) {
                case "1" -> {
                    ui.info("Välj mellan 1-3 vilken produkt du vill lägga till\n" +
                            "1: Dator\n" +
                            "2: Telefon\n" +
                            "3: TV");
                    String choice2 = ui.prompt("Val: ");
                    Product newProduct = null;

                    switch (choice2) {
                        case "1" -> newProduct = ui.createComputer();
                        case "2" -> newProduct = ui.createPhone();
                        case "3" -> newProduct = ui.createTelevision();
                        default -> ui.info("Ogiltigt val, vänligen välj mellan 1-3");
                    }

                    try {
                        if (newProduct != null) {
                            Files.writeString(file,
                                    newProduct.toFileString() +
                                            System.lineSeparator(),
                                    StandardOpenOption.CREATE,
                                    StandardOpenOption.APPEND
                            );
                        }
                        ui.info("Produkten har lagts till!");

                    } catch (IOException e) {
                        ui.info("Fel vid append: " + e.getMessage());
                    }
                }
                case "2" -> {
                    if (!Files.exists(file)) {
                        ui.info("Filen hittades inte, kan inte lista produkterna");
                    }
                    try {
                        List<String> lines = Files.readAllLines(file);

                        for (String line : lines) {
                            Product product = Product.fromFileString(line);
                            System.out.println(product);
                        }

                    } catch (IOException e) {
                        System.out.println("Fel vid inläsning av filen: " + e.getMessage());
                    }
                }
                case "3" -> {
                    String searchNumber = ui.prompt("Ange artikelnummer du vill söka efter: ");

                    List<String> lines = Files.readAllLines(file);
                    boolean found = false;

                    for (String line : lines) {
                        Product product = Product.fromFileString(line);

                        if (product.getArticleNumber().equals(searchNumber)) {
                            ui.info("Produkten finns i produktlistan!\n" +
                                    product);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        ui.info("Produkten finns inte i produktlistan");
                    }
                }
                case "4" -> {
                    ui.info("Programmet avslutas..");
                    isRunning = false;
                }
            }


        }

    }
}


