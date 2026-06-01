/*
Tenth Program -

✅ List of 32 String Methods in Java
No.	Method	Description
1	charAt(int index)	Returns the character at the specified index.
2	length()	Returns the length of the string.
3	concat(String str)	Concatenates the specified string to the end of this string.
4	equals(Object obj)	Compares two strings (case-sensitive).
5	equalsIgnoreCase(String anotherString)	Compares two strings (case-insensitive).
6	compareTo(String anotherString)	Compares two strings lexicographically.
7	compareToIgnoreCase(String anotherString)	Compares two strings lexicographically, ignoring case.
8	toLowerCase()	Converts all characters to lowercase.
9	toUpperCase()	Converts all characters to uppercase.
10	trim()	Removes leading and trailing spaces.
11	substring(int beginIndex)	Returns substring from the specified index.
12	substring(int beginIndex, int endIndex)	Returns substring from beginIndex to endIndex (excluding endIndex).
13	replace(char oldChar, char newChar)	Replaces all occurrences of a character.
14	replaceAll(String regex, String replacement)	Replaces each substring that matches the given regex.
15	replaceFirst(String regex, String replacement)	Replaces the first occurrence of a regex pattern.
16	split(String regex)	Splits the string into an array based on regex.
17	join(CharSequence delimiter, CharSequence... elements)	Joins multiple strings with a delimiter.
18	startsWith(String prefix)	Checks if the string starts with a specific prefix.
19	endsWith(String suffix)	Checks if the string ends with a specific suffix.
20	contains(CharSequence s)	Checks if the string contains a specific sequence.
21	indexOf(String str)	Returns the index of the first occurrence of a substring.
22	indexOf(String str, int fromIndex)	Returns the index of the first occurrence starting from a specific index.
23	lastIndexOf(String str)	Returns the index of the last occurrence of a substring.
24	isEmpty()	Checks if the string is empty ("").
25	matches(String regex)	Checks if the string matches the given regex pattern.
26	intern()	Returns the canonical representation of the string.
27	valueOf(int i)	Converts an int to a string. (Also works for other data types).
28	toCharArray()	Converts the string into a character array.
29	format(String format, Object... args)	Returns a formatted string using the specified format.
30	getBytes()	Converts the string into a byte array.
31	hashCode()	Returns the hash code of the string.
32	codePointAt(int index)	Returns the Unicode code point of the character at a specified index.
 */

package Day_17;

import java.util.Arrays;

public class Method_32 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Hello";
		String s2 = new String("Hello");
		String s3 = "Java";
		String s4 = "Java";
		String s5 = new String("Hello");
		String s6 = "JAVA";
		String s7 = "          HELLO          ";
		String s8 = "I am in Kolhapur.";
		String s9 = "abcd123xyz789";
		String s10 = "Java, Python, C++";
		String s11 = "";
		
		System.out.println(s1.charAt(3));
		System.out.println(s3.length());
		System.out.println(s1.concat(s3));
		System.out.println(s4.equals(s3));
		System.out.println(s4.equalsIgnoreCase(s6));
		System.out.println(s4.compareTo(s3));
		System.out.println(s6.toLowerCase());
		System.out.println(s3.toUpperCase());
		System.out.println(s7.trim());
		System.out.println(s1.substring(3));
		System.out.println(s1.substring(2, 4));
		System.out.println(s1.replace('l', 'p'));
		System.out.println(s8.replaceAll("Kolhapur", "Pune"));
		System.out.println(s9.replaceFirst("d", "#"));
		System.out.println(Arrays.toString(s10.split(",")));
		System.out.println(s1.join("-", "2025", "new"));
		System.out.println(s1.startsWith("H"));
		System.out.println(s4.endsWith("a"));
		System.out.println(s1.contains("lo"));
		System.out.println(s1.indexOf("o"));
		System.out.println(s11.isEmpty());
		System.out.println(s1.matches("Hello"));
		System.out.println(s1.intern());
		System.out.println(s1.valueOf(2));
		System.out.println(s1.toCharArray());
		System.out.println(s1.format("%s-%s", "Helllo", "World"));
		System.out.println(s1.getBytes());
		System.out.println(s1.hashCode());
		System.out.println(s1.codePointAt(3));
	}

}
