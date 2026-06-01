// Second Program -

package Day_14;

public class Encapulsation_Practcise {
	
	String name;
	int id;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Encapulsation_Practcise object = new Encapulsation_Practcise();
		object.setName("A");
		object.setId(2);
		System.out.println(object.getName()); 
		System.out.println(object.getId()); 
	}

}
