// Fourth Program 
// Tree Map Practice

package Day_28;

import java.security.KeyStore.Entry;
import java.util.Map;
import java.util.TreeMap;

public class Tree_Map_Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap<Integer, Integer> TMP = new TreeMap<>();
		
	//	TMP.put(null, null);
		TMP.put(0, 0);
		TMP.put(1, null);
		TMP.put(2, 2);
		TMP.put(3, null);
		TMP.put(4, 4);
		TMP.put(5, 0);
		TMP.put(0, 6);
		
		System.out.println(TMP);
		for(Map.Entry<Integer, Integer> TM: TMP.entrySet()) {
			System.out.println(TM.getKey() + " " + TM.getValue());
		}
		
		TMP.remove(3);
		System.out.println(TMP);
	}

}
