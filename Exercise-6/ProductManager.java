package exercise6;

public class ProductManager {
	public void urunBilgileriniGoster(Product product) {
		 // TODO 1: Getter metotlarıyla adı,
		 // fiyatı ve stok miktarını yazdırınız.
			System.out.println("Ürün: " + product.getName());
			System.out.println("Fiyat:" + product.getPrice());
			System.out.println("Stok:" + product.getStock());
			System.out.println("------------------------");
		 }
	
		 public void satisYap(Product product, int adet) {
		 // TODO 2: adet pozitif mi kontrol ediniz.
		 // Yeterli stok varsa stoktan düşünüz.
		 // Değilse uyarı mesajı gösteriniz.
		 // İPUCU: product.getStock(), product.setStock(...)
			if (adet <= 0) {
			System.out.println("Hata: Satış adedi pozitif olmalıdır!");
			} else if (adet > product.getStock()) {
			System.out.println("Yetersiz stok!");
			} else {
			int yeniStok = product.getStock() - adet;
			 product.setStock(yeniStok);

			 System.out.println(adet + " adet " + product.getName() + " satıldı.");  
			}	
		 }
		 
		 public void stokEkle(Product product, int adet) {
		 // TODO 3: adet pozitifse mevcut stoka ekleyiniz.
		 // Güncel stok miktarını yazdırınız.
			 if(adet > 0) {
				int yeniStok = product.getStock() + adet;
				product.setStock(yeniStok);
			 
			 	System.out.println(adet + " adet " + product.getName() + " stoka eklendi.");
		     	System.out.println("Güncel stok: " + product.getStock());
		    } else {
		    	System.out.println("Hata: Eklenecek adet pozitif olmalıdır!");
		    }
		 }

}
