package org.example;

public class OOPSPannerApp {
    public static void main(String[] args) {
 /*
========================== UC2 – OOPS Banner using '+' ==========================

UC2 Goal:
- Print the word "OOPS" as a banner using '*' and spaces.
- Maintain 7 lines height and 9 characters width per letter.
- Print each row using System.out.println().
- Use the '+' operator for string concatenation.

How UC2 Works:
- Each letter (O, O, P, S) is manually designed using '*' and spaces.
- Each System.out.println() represents one row of the banner.
- The '+' operator is used to combine letter patterns into a single line.

Example Idea:
System.out.println(" ***** " + " ***** " + " ****** " + " ***** ");

Drawbacks of UC2 Approach:
1. Java Strings are immutable.
2. Every '+' concatenation creates a new temporary String object.
3. Increased memory usage.
4. More work for the Garbage Collector.
5. Performance impact when many concatenations are used.
6. Code is not modular or reusable.
7. Lower maintainability and readability in larger programs.

Conclusion of UC2:
- Produces correct visual output.
- Easy to understand for beginners.
- Not memory-efficient or performance-optimized.


======================= UC3 – OOPS Banner using String.join() =======================

UC3 Goal:
- Produce the same "OOPS" banner output as UC2.
- Replace '+' concatenation with String.join().
- Improve memory efficiency, readability, and structure.

What is String.join():
- A static method in the String class.
- Combines multiple strings into a single string using a delimiter.
- Reduces creation of intermediate String objects.

Syntax Example:
String.join(" ", str1, str2, str3);

How UC3 Works:
- Each letter segment is stored as an individual string.
- String.join(" ", ...) is used to merge them into one line.
- Only one final String object is created per line.

Benefits of UC3:
1. Fewer temporary objects are created.
2. Reduced memory overhead.
3. Better runtime performance.
4. Cleaner and more readable code.
5. Encourages refactoring best practices.
6. Higher maintainability.
7. Aligns with professional coding standards.

Key Difference Summary:
UC2 -> Uses '+' which creates multiple temporary String objects.
UC3 -> Uses String.join() which creates a single efficient String.

Interview One-Line Explanation:
UC2 relies on string concatenation which increases memory overhead,
while UC3 uses String.join() for improved performance and cleaner code.

Final Conclusion:
- UC2 = Basic and functional implementation.
- UC3 = Optimized, efficient, and professional implementation.
*/


        System.out.println(String.join(" ",
                " *****  ", " *****  ", " ****** ", " *****  "));

        System.out.println(String.join(" ",
                "*     * ", "*     * ", "*     * ", "*     * "));

        System.out.println(String.join(" ",
                "*     * ", "*     * ", "*     * ", "*       "));

        System.out.println(String.join(" ",
                "*     * ", "*     * ", " ****** ", " *****  "));

        System.out.println(String.join(" ",
                "*     * ", "*     * ", "*       ", "      * "));

        System.out.println(String.join(" ",
                "*     * ", "*     * ", "*       ", "*     * "));

        System.out.println(String.join(" ",
                " *****  ", " *****  ", "*       ", " *****  "));
    }
}