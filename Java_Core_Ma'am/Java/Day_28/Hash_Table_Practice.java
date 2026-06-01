// Fifth Program -
// Hash Table Practice.

package Day_28;

import java.util.Map;
import java.util.Hashtable;

public class Hash_Table_Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hashtable<Integer, Integer> HTP = new Hashtable<>();
		
	//	HTP.put(null, 0);
		HTP.put(1, 1);
	//	HTP.put(2, null);
		HTP.put(3, 3);
		HTP.put(4, 4);
		HTP.put(3, 5);
		HTP.put(6, 6);
		HTP.put(7, 3);
		HTP.put(8, 8);
		HTP.put(9, 9);
		
		System.out.println(HTP);
		
		for(Map.Entry<Integer, Integer> HT: HTP.entrySet()) {
			System.out.println(HT.getKey() + " " + HT.getValue());
		}
		
		HTP.remove(8);
		System.out.println(HTP);
	}

}
