package objects.com;
class Books {
	private String title;
	private String author;
	private double price;
	private int stock;
	
	Books(String title, String author, double price, int stock){
		this.title = title;
		this.author = author;
		this.price = price;
		this.stock = stock;
		
	}
	public String getTitle() {
		return title;
	}
	public String getauthor() {
		return author;
	}
	public double getPrice() {
		return price;
	}
	public int getStock() {
		return stock;
	}
	

	
}

public class OnlineBookstore {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
