package se.iths.joakim.projekt2vg;

public abstract class Product {

    private String articleNumber;
    private String title;
    private String price;
    private String description;

    public Product(String articleNumber, String title, String price, String description) {
        this.articleNumber = articleNumber;
        this.title = title;
        this.price = price;
        this.description = description;
    }


    public abstract String category();


    public String getArticleNumber() {
        return articleNumber;
    }

    public void setArticleNumber(String articleNumber) {
        this.articleNumber = articleNumber;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String toFileString() {
        return String.join(";",
                category(),
                articleNumber,
                title,
                price,
                description);
    }

    public static Product fromFileString(String line) {
        String[] parts = line.split(";");
        String category = parts[0];
        String articleNumber = parts[1];
        String title = parts[2];
        String price = parts[3];
        String description = parts[4];

        return switch (category) {
            case "Dator" -> new Computer(articleNumber, title, price, description);
            case "Telefon" -> new Phone(articleNumber, title, price, description);
            case "TV" -> new Television(articleNumber, title, price, description);
            default -> throw new IllegalArgumentException("Invalid category");
        };
    }
}
