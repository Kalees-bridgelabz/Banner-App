package org.example;

/*
============================== UC5 – OOPS BANNER USING INLINE ARRAY INITIALIZATION ==============================

UC5 Goal:
- Produce the same “OOPS” banner output as UC4.
- Combine array declaration, initialization, and population in a single statement.
- Use String.join() directly inside the array initializer.
- Retain the loop-based printing approach for modularity and reusability.


-------------------------------- WHY UC5 IS NEEDED (DRAWBACK OF UC4) --------------------------------

In UC4:
- The array is declared first.
- Each index is then populated using separate assignment statements.
- This increases the number of lines of code and makes it verbose.

Example UC4 Style:
String[] banner = new String[7];
banner[0] = ...;
banner[1] = ...;

Problems:
- More code volume.
- Less concise.
- Extra population statements reduce readability.


-------------------------------- UC5 IDEA --------------------------------

UC5 Solution:
- Declare and initialize the array in one step.
- Use array literal syntax {} to define values inline.
- Each array element is the result of a String.join() call.

Meaning:
No separate population lines.
All banner rows are visible in one compact structure.


-------------------------------- HOW UC5 WORKS --------------------------------

Step 1:
Create the String array inline with {} braces.

Step 2:
Construct each banner line using String.join() directly inside the initializer.

Step 3:
Use an enhanced for-loop to print each line.


-------------------------------- SAMPLE STRUCTURE IDEA --------------------------------

String[] banner = {
    String.join(" ", ...),
    String.join(" ", ...),
    ...
};

for (String line : banner) {
    System.out.println(line);
}


-------------------------------- BENEFITS OF UC5 --------------------------------

1. Code Conciseness
   - Fewer lines of code.
   - Eliminates verbose population statements.

2. Improved Readability
   - All banner lines are visible in one compact block.

3. Reduced Variables
   - No intermediate assignment variables required.

4. Maintains Modularity
   - Still uses array + loop structure.

5. Clean Professional Code
   - Aligns with common industry practices.

6. Easy Maintenance
   - Changes can be made in a single location.


-------------------------------- OUTPUT --------------------------------

- Output is identical to UC4.
- Visual banner remains unchanged.
- Seven-line height and proper alignment are preserved.


-------------------------------- FINAL UC5 CONCLUSION --------------------------------

UC5 = UC4 + Conciseness.

Structure: Same
Logic: Same
Output: Same
Code Length: Shorter
Readability: Higher
Professional Quality: Improved


-------------------------------- OVERALL UC PROGRESSION --------------------------------

UC2 -> Uses '+' operator; basic approach with higher memory overhead.
UC3 -> Uses String.join(); improves string memory efficiency.
UC4 -> Uses Array + Loop; improves modularity and maintainability.
UC5 -> Uses Inline Array + Loop; improves conciseness while keeping modularity.


INTERVIEW ONE-LINE SUMMARY:
UC5 uses inline array initialization with String.join() to create concise, readable, and modular banner code without sacrificing performance or maintainability.
*/


public class OOPSPannerApp {
    public static void main(String[] args) {
        String[] banner = {
                String.join(" ", " *****  ", " *****  ", " ****** ", " *****  "),
                String.join(" ", "*     * ", "*     * ", "*     * ", "*     * "),
                String.join(" ", "*     * ", "*     * ", "*     * ", "*       "),
                String.join(" ", "*     * ", "*     * ", " ****** ", " *****  "),
                String.join(" ", "*     * ", "*     * ", "*       ", "      * "),
                String.join(" ", "*     * ", "*     * ", "*       ", "*     * "),
                String.join(" ", " *****  ", " *****  ", "*       ", " *****  ")
        };
        for (String line : banner) {
            System.out.println(line);
        }
    }
}