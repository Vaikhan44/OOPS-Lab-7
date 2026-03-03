package library;

public class Periodical extends Book {
	String period;

    Periodical(int bookID, String title, String author, double price, String period) {
        super(bookID, title, author, price);
        this.period = period;
    }

    void modify(double newPrice, String newPeriod) {
        this.price = newPrice;
        this.period = newPeriod;
    }

    void displayPeriodical() {
        display();
        System.out.println("Period: " + period);
    }
    
	
}
