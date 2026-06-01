// Seventh Program -
// Add 5 books.

package Day_24;

import java.util.ArrayList;

public class Task_ArrayList_Book {
	String name;
	String author;
	int price;
	int id;
	
	public Task_ArrayList_Book(String name, String author, int price, int id) {
		this.name = name;
		this.author = author;
		this.price = price;
		this.id = id;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String name;
//		String author;
//		int price;
//		int id;
		
		Task_ArrayList_Book book1 = new Task_ArrayList_Book("Fundamentals of Astronomy", "Jayant Naralikar", 500, 1000);
		Task_ArrayList_Book book2 = new Task_ArrayList_Book("EvolutionX", "Amol Nitave", 100, 250);
		Task_ArrayList_Book book3 = new Task_ArrayList_Book("Agni Pankh", "APJ Kalam", 250, 360);
		Task_ArrayList_Book book4 = new Task_ArrayList_Book("Dynaneshwari", "Sant Dynaneshear", 400, 1100);
		Task_ArrayList_Book book5 = new Task_ArrayList_Book("Chess", "Karl Mangnson", 50, 55);
		
		ArrayList<Task_ArrayList_Book> al = new ArrayList<>();
		al.add(book1);
		al.add(book2);	
		al.add(book3);
		al.add(book4);
		al.add(book5);
		
		for(Task_ArrayList_Book a: al) {
			System.out.println(a.name + " " + a.author + " Rs." + a.price + " id - " + a.id);
		}
	}

}
