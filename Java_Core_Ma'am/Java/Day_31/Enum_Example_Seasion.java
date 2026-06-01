/*
// Second Program
// Season Enum Set Example.
*/

package Day_31;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;

enum season {
	Summer, Monsoon ,Winter;
}

public class Enum_Example_Seasion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<season> s = EnumSet.of(season.Summer);
		
		Iterator<season> it = s.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		Set<season> a = EnumSet.allOf(season.class);
		Iterator<season> i = a.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
	}

}
