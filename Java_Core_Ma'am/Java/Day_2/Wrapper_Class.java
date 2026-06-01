/*
Wrapper Class -
First Program.

// Wrapper Class is a mechanism to convert primitive data types into Non-primitive (object) data types and vice versa.
// Wrapper Class has 2 types: 
// 1) Autoboxing: Automatically converts a primitive data type into its Wrapper Class (e.g., int → Integer).
// 2) Unboxing: Automatically converts a Wrapper Class object back into its primitive type (e.g., Integer → int).

// All primitive types (e.g., int, float, char, boolean) have corresponding Wrapper Classes (e.g., Integer, Float, Character, Boolean).

// Wrapper Classes are part of the java.lang package, and we use them for operations like type conversion, parsing, and using collections.
// Example:
// Autoboxing: int a = 10; Integer obj = a;
// Unboxing: Integer obj = 10; int a = obj;

// Primitive types store raw values with limited memory (e.g., int = 4 bytes).
// Wrapper Classes store additional metadata and use more memory.
 */

package Day_2;

public class Wrapper_Class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int p = 89;
		Integer o = new Integer(p);
		System.out.println(o);
		
		float q = 67.9f;
		Float r = new Float(q);
		System.out.println(r);
		
		short s = 9;
		Short t = new Short(s);
		System.out.println(t);
		
		long u = 888888888;
		Long v = new Long(u);
		System.out.println(v);
		
		double w = 444444444;
		Double x = new Double(w);
		System.out.println(x);
		
		boolean y = true;
		Boolean z = new Boolean(y);
		System.out.println(z);
		
		byte a = 100;
		Byte b = new Byte(a);
		System.out.println(b);
		
		char c = 'd';
		Character e = new Character(c);
		System.out.println(e);
		
		String f = "Kolhapur, Pune, Maharashtra, India, Asia, World, Earth, Solar System, Milkiway, Universe";
		String g = new String(f);
		System.out.println(g);
	}

}
