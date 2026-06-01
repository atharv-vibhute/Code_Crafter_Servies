/*
// Second Program -
// String Conversion:
// 1. String -> int, float, short, double, long 
//    (using parse methods: Integer.parseInt(str), Float.parseFloat(str), 
//     Short.parseShort(str), Double.parseDouble(str), Long.parseLong(str))
// 2. int, float, short, double, long -> String 
//    (using String.valueOf(value) or concatenation with "")
// Note: String (non-primitive datatype) is a class in Java.
 */

/*
 String Conversion
String -> int, float, short, double, long

A String can be converted into these primitive data types using their respective wrapper class methods like Integer.parseInt, Float.parseFloat, etc.
Example:
java
Copy
Edit
String str = "123";
int num = Integer.parseInt(str);       // Converts String to int
float f = Float.parseFloat(str);       // Converts String to float
short s = Short.parseShort(str);       // Converts String to short
double d = Double.parseDouble(str);    // Converts String to double
long l = Long.parseLong(str);          // Converts String to long
int, float, short, double, long -> String

A primitive data type can be converted into a String using String.valueOf() or concatenating it with an empty String ("").
Example:
java
Copy
Edit
int num = 123;
String str = String.valueOf(num);      // Converts int to String
String str2 = num + "";                // Another way to convert int to String
 */

package Day_2;

public class String_Conversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("String into int, float, short, double & long");
		String H = "1234";
		
		int i = Integer.parseInt(H);
		System.out.println(i);
		
		float j = Float.parseFloat(H);
		System.out.println(j);
		
		short k = Short.parseShort(H);
		System.out.println(k);
		
		double l = Double.parseDouble(H);
		System.out.println(l);
		
		long o = Long.parseLong(H);
		System.out.println(o);
		
		System.out.println("int, float, short, double & long into String");
		
		int p = 789;
		String q = String.valueOf(p);
		System.out.println(p);
		String r = p + "";
		System.out.println(r);
		
		float s = 98.65f;
		String t = String.valueOf(s);
		System.out.println(t);
		String u = s + "";
		System.out.println(u);
		
		short v = 9;
		String w = String.valueOf(v);
		System.out.println(w);
		String x = v + "";
		System.out.println(x);
		
		double y = 555555555;
		String z = String.valueOf(y);
		System.out.println(z);
		String a = z + "";
		System.out.println(a);
		
		long b = 789456123;
		String c = String.valueOf(b);
		System.out.println(c);
		String d = b + "";
		System.out.println(d);
	}

}
