public class Clothes extends Product {
    public Clothes(int articleNumber, String title, int price, String description) {
        super(articleNumber, title, price, description);
    }

    @Override
    public String category() {
        return "Kläder";
    }
}
