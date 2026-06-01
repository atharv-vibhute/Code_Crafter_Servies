// Second Program -
// Hash Map Practice

package Day_28;

import java.util.HashMap;
import java.util.Map.Entry;

public class Hash_Map_Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Integer> HMP = new HashMap<>();
		HMP.put("One", 1);
		HMP.put(null, null);
		HMP.put("Null", null);
		HMP.put("Two", 2);
		HMP.put("", null);
		HMP.put("Three", 3);
		HMP.put("Four", 4);
		HMP.put("", 3);
		HMP.put("Five", 5);
		
		System.out.println(HMP);
		
		for(Entry<String, Integer> HM: HMP.entrySet()) {
			System.out.println(HM.getKey() + " " + HM.getValue());
		}
		
		HMP.remove("");
		System.out.println(HMP);
	}

}
