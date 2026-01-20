public class Electronics extends Product {
    public Electronics(int articleNumber, String title, int price, String description) {
        super(articleNumber, title, price, description);
    }

    @Override
    public String category() {
        return "Elektronik";
    }
}



