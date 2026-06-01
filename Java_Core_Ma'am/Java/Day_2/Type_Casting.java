/*
// Third Program -
Type Casting in Java:
1. **Widening (Implicit Casting):**
   - Automatically converts a smaller type to a larger type.
   - Example: 
       - int → float, long, double
       - short → int, long, float, double
       - long → double
       - float → double
   - No data loss occurs during widening.

2. **Narrowing (Explicit Casting):**
   - Requires explicit type casting and may result in data loss.
   - Example: 
       - float → int, long, short
       - double → int, long, float, short
       - long → int, float, short
       - int → short
   - Use `(type)` in front of the value to perform explicit casting.

3. **`valueOf`:**
   - NOT used for primitive-to-primitive conversion.
   - It is used for creating wrapper objects (Autoboxing) or converting `String` to objects.

4. **Key Points:**
   - Widening casting is safe and automatic.
   - Narrowing casting requires caution to avoid data loss.
   - Always ensure explicit casting when narrowing to avoid compilation errors.
*/

package Day_2;

public class Type_Casting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Widening (Implicit Casting)");
		short e = 7890;
		System.out.println(e);
		
		int f = (int)e;
		System.out.println(f);
		
		float g = (float)e;
		System.out.println(g);
		
		long h = (long)e;
		System.out.println(h);
		
		double i = (double)e;
		System.out.println(i);
		
		System.out.println("Narrowing (Explicit Casting)");
		double j = 123456789.987654321;
		System.out.println(j);
		
		long k = (long)j;
		System.out.println(k);
		
		float l = (float)j;
		System.out.println(l);
		
		int o = (int)j;
		System.out.println(o);
		
		short p = (short)j;
		System.out.println(p);
	}

}
