import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        // Lägg till produkter i listan
        products.add(new Book(80070, "bookie", 870, "en bok om allt"));
        products.add(new Electronics(90001, "iPhone", 12000, "mobiltelefon"));
        products.add(new Clothes(70010, "T-shirt", 199, "svart t-shirt"));

        // Lista alla produkter
        System.out.println("Alla produkter:");
        for (Product p : products) {
            System.out.println(
                    p.getArticleNumber() + " | " +
                            p.getTitle() + " | " +
                            p.getPrice() + " kr | " +
                            p.category() + " | " +
                            p.getDescription()
            );
        }
    }
}
