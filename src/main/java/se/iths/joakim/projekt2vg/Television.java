package se.iths.joakim.projekt2vg;

public class Television extends Product {

    public Television(String articleNumber, String title, String price, String description) {
        super(articleNumber, title, price, description);
    }

    @Override
    public String category() {
        return "TV";
    }

    @Override
    public String toString() {
        return category() + " - " + getTitle() + " - " + getArticleNumber() + " - " + getPrice() + "kr - " + getDescription();
    }
}
