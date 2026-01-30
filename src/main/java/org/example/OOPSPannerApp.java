package org.example;

/*
============================== UC6 – REFACTOR BANNER LOGIC INTO FUNCTIONS ==============================

UC6 Goal:
- Keep the same “OOPS” banner output as UC5.
- Refactor banner construction logic into separate helper methods.
- Improve modularity, reusability, and maintainability.
- Call these methods during array initialization and print using a loop.


-------------------------------- WHY UC6 IS NEEDED (DRAWBACK OF UC5) --------------------------------

In UC5:
- Inline array initialization is concise.
- However, all pattern strings are still hardcoded.
- Logic for each letter is embedded directly in the array.
- Difficult to reuse or extend for other words.
- Reduces modularity and violates the DRY (Don’t Repeat Yourself) principle.

Problem Summary:
- Hardcoded patterns.
- Low reuse potential.
- Harder to maintain if patterns change.


-------------------------------- UC6 IDEA --------------------------------

UC6 Solution:
- Create dedicated static helper methods for each letter pattern.
  Example: getOPattern(), getPPattern(), getSPattern()
- Each method returns a String array representing 7 lines of that letter.
- In main logic, call these methods and compose the final banner lines.
- Use a loop to print the final banner.

Meaning:
Pattern generation is abstracted into reusable, well-named methods.


-------------------------------- KEY CONCEPTS USED --------------------------------

1. Static Methods
   - Belong to the class, not an object.
   - Suitable for utility or stateless operations.
   - No object instantiation required.

2. Helper Methods
   - Small utility methods focused on a single responsibility.
   - Here, each builds one character’s pattern.

3. Method Abstraction
   - Hides complex pattern creation behind clear method names.
   - Main method becomes cleaner and easier to read.

4. DRY Principle (Don’t Repeat Yourself)
   - Avoids duplicating pattern logic (e.g., letter 'O' appears twice in "OOPS").
   - Centralizes pattern definitions in one place.

5. Array Initialization via Methods
   - Use method return values to populate arrays.

6. Loop-Based Rendering
   - Use enhanced for-loop to print lines sequentially.


-------------------------------- HOW UC6 WORKS (HIGH LEVEL) --------------------------------

Step 1:
Define static helper methods:
- getOPattern()
- getPPattern()
- getSPattern()

Each method returns a String[] of 7 lines using String.join() internally.

Step 2:
In main(), call these methods and combine their rows to form the final banner array.

Step 3:
Use an enhanced for-loop to print each assembled line.


-------------------------------- SAMPLE STRUCTURE IDEA --------------------------------

static String[] getOPattern() { ... }
static String[] getPPattern() { ... }
static String[] getSPattern() { ... }

public static void main(String[] args) {
    // compose banner lines using method results
    // loop and print
}


-------------------------------- BENEFITS OF UC6 --------------------------------

1. Reusability
   - Same letter methods can be used for other words.

2. Modularity
   - Each letter has its own method with a single responsibility.

3. Encapsulation
   - Implementation details of patterns are hidden inside methods.

4. Readability
   - Main logic is clean and self-explanatory.

5. Maintainability
   - Changes to a letter pattern are made in one place only.

6. DRY Compliance
   - Eliminates duplicate pattern code (especially repeated letters).

7. Code Composition
   - Demonstrates assembling a larger output from smaller reusable units.


-------------------------------- OUTPUT --------------------------------

- Visual output remains identical to UC5.
- 7-line height and fixed width alignment preserved.
- Only internal structure changes for better quality.


-------------------------------- FINAL UC6 CONCLUSION --------------------------------

UC6 = UC5 + Abstraction + Reusability.

Structure: More modular
Logic: Abstracted into methods
Output: Same
Maintainability: High
Professional Quality: Very High


-------------------------------- OVERALL UC PROGRESSION --------------------------------

UC2 -> '+' concatenation; basic, high memory overhead.
UC3 -> String.join(); improved string efficiency.
UC4 -> Array + Loop; improved modularity and reduced repetition.
UC5 -> Inline Array + Loop; concise and readable.
UC6 -> Helper Methods + Loop; maximum reusability, abstraction, and maintainability.


INTERVIEW ONE-LINE SUMMARY:
UC6 refactors banner generation into reusable helper methods, applying abstraction and the DRY principle to produce clean, modular, and maintainable code without changing the output.
*/

public class OOPSPannerApp {
    public static void main(String[] args) {

        String[] o1 = getOPattern();
        String[] o2 = getOPattern();
        String[] p  = getPPattern();
        String[] s  = getSPattern();

        // Final banner lines
        String[] banner = new String[7];

        for (int i = 0; i < 7; i++) {
            banner[i] = String.join(" ", o1[i], o2[i], p[i], s[i]);
        }

        // Print using enhanced for loop
        for (String line : banner) {
            System.out.println(line);
        }
    }

    // O Pattern
    static String[] getOPattern() {
        return new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        };
    }

    // P Pattern
    static String[] getPPattern() {
        return new String[]{
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        };
    }

    // S Pattern
    static String[] getSPattern() {
        return new String[]{
                " ***** ",
                "*     *",
                "*      ",
                " ***** ",
                "      *",
                "*     *",
                " ***** "
        };
    }
}