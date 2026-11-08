package exercise6;

public class Product {
	// Instance variables
	 private String name;
	 private double price;
	 private int stock;
	 // Constructor
	
	 public Product(String name, double price, int stock) {
	 // TODO 1: Değerleri alanlara atayınız.
		 this.name = name;
		 this.price = price;
		 this.stock = stock;
	 }
	
	 // Getter methods
	 public String getName() {
	 // TODO 2: Ürün adını döndürünüz.
		 return name;
	 }
	 public double getPrice() {
	 // TODO 3: Ürün fiyatını döndürünüz.
		 return price;
	 }
	 public int getStock() {
	 // TODO 4: Stok miktarını döndürünüz.
		 return stock;
	 }
	
	 // Setter methods
	 public void setPrice(double price) {
	 // TODO 5: price > 0 ise güncelleyiniz;
		 if(price > 0) {
			 this.price = price;		 
	 // aksi durumda uyarı mesajı yazdırınız.
		 } else {
			 System.out.println("Hata: Fiyat 0'dan büyük olmalıdır!");
		 }
	 }
	  
	 public void setStock(int stock) {
	 // TODO 6: stock >= 0 ise güncelleyiniz;
		 if(stock>=0) {
			 this.stock = stock;
	 // aksi durumda uyarı mesajı yazdırınız.
		 } else {
			 System.out.println("Hata: Stok negatif olamaz!");
		 }
	 }
}
