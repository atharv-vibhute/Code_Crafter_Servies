/*
// First Program -
Encapsulation:
- Encapsulation is the process of binding data and methods into a single unit (class).
- It helps in data hiding and protects the data from unauthorized access.
- To set the value of a variable, we use a **setter** method.
- To get (print) the value of a variable, we use a **getter** method.
*/

package Day_14;

public class Encapulation {
	
	int id;
	String nm;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNm() {
		return nm;
	}

	public void setNm(String nm) {
		this.nm = nm;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			Encapulation e=new Encapulation();
			e.setId(12);
			System.out.println(e.getId());
	}

}
