package se.iths.joakim.projekt2vg;

public class Computer extends Product {

    public Computer(String articleNumber, String title, String price, String description) {
        super(articleNumber, title, price, description);
    }

    @Override
    public String category() {
        return "Dator";
    }

    @Override
    public String toString() {
        return category() + " - " + getTitle() + " - " + getArticleNumber() + " - " + getPrice() + "kr - " + getDescription();
    }
}