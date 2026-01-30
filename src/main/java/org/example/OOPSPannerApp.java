package org.example;
/*
============================== OOPS BANNER – UC2, UC3, UC4 SUMMARY ==============================

This program prints the word "OOPS" as a banner using '*' and spaces.
Each letter is displayed in a 7-line height and fixed width format.
Different use cases (UC2, UC3, UC4) improve the code step-by-step in terms of performance,
readability, modularity, and maintainability.


-------------------------------- UC2 – Using '+' String Concatenation --------------------------------

Goal:
- Print the "OOPS" banner using '*' and spaces.
- Use multiple System.out.println() statements.
- Combine strings using the '+' operator.

How It Works:
- Each letter pattern is written manually.
- Each line is printed separately.
- '+' is used to merge strings for each banner row.

Advantages:
- Very simple and beginner-friendly.
- Easy to understand string concatenation.

Drawbacks:
- Java Strings are immutable.
- Every '+' operation creates a new temporary String object.
- High memory usage and unnecessary garbage collection.
- Repetitive print statements.
- Hard to maintain and modify.
- Not modular or reusable.

Conclusion UC2:
- Functionally correct.
- Not optimized for performance or scalability.


-------------------------------- UC3 – Using String.join() --------------------------------

Goal:
- Produce the same banner output as UC2.
- Replace '+' concatenation with String.join().
- Improve memory efficiency and readability.

How It Works:
- String.join(" ", str1, str2, ...) combines strings using a delimiter.
- Reduces creation of intermediate String objects.
- Still uses multiple println statements.

Advantages:
- Fewer temporary objects created.
- Cleaner and more readable syntax.
- Better performance compared to '+'.
- More professional coding style.

Drawbacks:
- Print statements are still repetitive.
- Code structure is not fully modular.
- Maintainability is improved but not optimal.

Conclusion UC3:
- Optimizes string creation.
- Improves performance and readability.
- Still lacks structural modularity.


-------------------------------- UC4 – Using String Array and Loop --------------------------------

Goal:
- Maintain the same banner output.
- Store all banner lines in a String array.
- Use a loop to print them instead of multiple println statements.

How It Works:
- A String array holds all banner lines.
- Each line is constructed using String.join().
- A for-each loop iterates through the array and prints each line.

Advantages:
- Eliminates repetitive print statements.
- Centralizes banner data in one structure.
- Easy to update, extend, or modify.
- Improves readability and maintainability.
- Supports scalability and reusability.
- Demonstrates data organization using arrays and loops.

Drawbacks:
- Slightly more complex for beginners compared to UC2.

Conclusion UC4:
- Best structured and most maintainable approach.
- Professional and scalable solution.


-------------------------------- FINAL COMPARISON --------------------------------

UC2 -> Basic implementation using '+'; high memory overhead and repetitive code.
UC3 -> Uses String.join(); better memory efficiency but still repetitive printing.
UC4 -> Uses String array and loop; modular, reusable, and maintainable.


Interview One-Line Summary:
UC2 focuses on basic string concatenation, UC3 improves memory efficiency with String.join(),
and UC4 enhances modularity and maintainability by using arrays and loops.


Overall Learning Outcome:
- Understand String immutability and memory impact.
- Learn efficient string building techniques.
- Practice refactoring for better code quality.
- Apply arrays and loops to reduce repetition and improve scalability.
*/


public class OOPSPannerApp {
    public static void main(String[] args) {
        String[] banner = new String[7];

        banner[0] = String.join(" ", " ***** ", " ***** ", " ****** ", " ***** ");
        banner[1] = String.join(" ", "*     *", "*     *", "*     *", "*     *");
        banner[2] = String.join(" ", "*     *", "*     *", "*     *", "*");
        banner[3] = String.join(" ", "*     *", "*     *", " ******", " ***** ");
        banner[4] = String.join(" ", "*     *", "*     *", "*", "     *");
        banner[5] = String.join(" ", "*     *", "*     *", "*", "*     *");
        banner[6] = String.join(" ", " ***** ", " ***** ", "*", " ***** ");

        for(String line : banner) {
            System.out.println(line);
        }
    }
}