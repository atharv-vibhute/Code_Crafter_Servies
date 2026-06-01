/*
// Third Program -
// ✅ EnumMap in Java
//
// 🔹 What is EnumMap?
//   - EnumMap is a specialized implementation of the **Map** interface for storing Enum keys (constants) with associated values.
//   - It is part of the `java.util` package.
//   - `enum` is a **keyword in Java** used to define a collection of named constant values.
//
// 🔹 Key Features:
//   - **Optimized for Enums**: Works only with Enum keys (cannot store other types).
//   - **Faster than HashMap**: Internally uses **array-based storage** for high performance.
//   - **Does not allow null keys**: Adding `null` as a key will throw a `NullPointerException`.
//
// 🔹 Syntax:
//     EnumMap<Month, String> monthMap = new EnumMap<>(Month.class);
//
// 🔹 Required Imports:
import java.util.EnumMap;
import java.util.Map;

// 🔹 Steps to Implement:
//   1️) Define an `enum` with unique keys (null keys are not allowed).
//   2️) Use `.put()` method to assign values to keys.
//   3️) Use a loop to print the elements.
//
// 🔹 Important Notes:
//   - Not all Enum keys need to have values. If a key is not assigned a value, accessing it will return `null`.
//   - Adding a value to a key outside the defined `enum` is not allowed.
*/
   
package Day_31;

import java.time.Month;
import java.util.EnumMap;

enum month {
	January, February, March, April, May, June, July, August, September, Octomber, November, December;
}

public class Enum_Map_Example_Month {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EnumMap<month, String> MonthMap = new EnumMap<>(month.class);
		
		MonthMap.put(month.January, "Starting Month of the Year");
		MonthMap.put(month.June, "Middle Month of the Year");
		MonthMap.put(month.January, null);
		MonthMap.put(month.July, null);
		MonthMap.put(month.August, null);
		MonthMap.put(month.November ,"End Month of Year");
		MonthMap.put(month.December, "End Month of Year");
		
		for(month m: MonthMap.keySet()) {
			System.out.println(m + " : " + MonthMap.get(m));
		}
	}

}
