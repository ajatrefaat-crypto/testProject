public class Main {
    public static void main(String[] args) {

        Product bookie = new Book(80070, "bookie", 870, "en bok om allt");
        System.out.println(bookie.getTitle() + " - " + bookie.getDescription());
        System.out.println("Kategori: " + bookie.category());

        Product phone = new Electronics(90001, "iPhone", 12000, "mobiltelefon");
        System.out.println(phone.getTitle() + " - " + phone.getDescription());
        System.out.println("Kategori: " + phone.category());

        Product tshirt = new Clothes(70010, "T-shirt", 199, "svart t-shirt");
        System.out.println(tshirt.getTitle() + " - " + tshirt.getDescription());
        System.out.println("Kategori: " + tshirt.category());
    }
}
