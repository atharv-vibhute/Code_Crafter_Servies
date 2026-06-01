// Third Program -
// LinkedHashMap Practice.

package Day_28;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class Linked_Hash_Map_Pratice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashMap<String, String> LHMP = new LinkedHashMap<>();
		
		LHMP.put(null, "Null");
		LHMP.put("One", "I");
		LHMP.put("Null", "");
		LHMP.put("Two", "II");
		LHMP.put("", "Null");
		LHMP.put("Three", "III");
		LHMP.put("Null", "IV");
		LHMP.put("Five", "V");
		LHMP.put("Six", "");
		LHMP.put("Seven", "VII");
		LHMP.put(null, "VIII");
		LHMP.put("Nine", "IX");
		
		System.out.println(LHMP);
		
		for(Entry<String, String> LHM: LHMP.entrySet()) {
			System.out.println(LHM.getKey() + " " + LHM.getValue());
		}
		
		LHMP.remove(null);
		System.out.println(LHMP);
	}

}
