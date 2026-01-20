public abstract class Product {
    protected int articleNumber;
    protected String title;
    protected int price;
    protected String description;

    public Product(int articleNumber, String title, int price, String description) {
        this.articleNumber = articleNumber;
        this.title = title;
        this.price = price;
        this.description = description;
    }

    public int getArticleNumber() { return articleNumber; }
    public String getTitle() { return title; }
    public int getPrice() { return price; }
    public String getDescription() { return description; }

    public void setArticleNumber(int articleNumber) { this.articleNumber = articleNumber; }
    public void setTitle(String title) { this.title = title; }
    public void setPrice(int price) { this.price = price; }
    public void setDescription(String description) { this.description = description; }

    public abstract String category();
}
