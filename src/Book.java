public class Book extends Product {
    public Book(int articleNumber, String title, int price, String description) {
        super(articleNumber, title, price, description);
    }

    @Override
    public String category() {
        return "Bok";
    }
}

