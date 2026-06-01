// Fifth Program - 
// Add 5 Prdouct 

package Day_25;

import java.util.HashSet;

class product {
	String name;
	int quantity;
	int price;
	
	public product(String name, int quantity, int price) {
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}
	
	public product() {
		this.name = "Unknown Product";
		this.quantity = 0;
		this.price = 0;
	}
	
	public product(Object obj) {
		this.name = "Null";
		this.quantity = 0;
		this.price = 0;
	}
}

public class Task_product_Hash_Set {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		product p1 = new product("Soap", 1, 50);
		product p2 = new product("Shampoo", 1, 100);
		product p3 = new product("Face Cream", 1, 250);
		product p4 = new product("Mouth Freshnar", 1, 80);
		product p5 = new product("Conditioner", 1, 90);
		product p6 = new product();
		
		HashSet<product> hs = new HashSet<>();
		
		hs.add(p1);
		//hs.add(null);
		hs.add(p2);
		hs.add(p3);
		hs.add(p1);
		hs.add(p4);
		hs.add(p5);
		hs.add(p6);
		
		for(product p : hs) {
			System.out.println("Name: " + p.name + " Quantity: " + p.quantity + " Price: Rs." + p.price);
		}
	}

}
