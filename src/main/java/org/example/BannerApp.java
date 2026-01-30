package org.example;

/*
============================== UC7 – STORE CHARACTER PATTERN IN A CLASS ==============================

UC7 Goal:
- Keep the same “OOPS” banner output as previous UCs.
- Introduce a dedicated class to store each character and its 7-line banner pattern.
- Centralize pattern management for better scalability and maintainability.
- Apply OOP principles like Encapsulation, Modularity, and Reusability.


-------------------------------- WHY UC7 IS NEEDED (DRAWBACK OF UC6) --------------------------------

In UC6:
- We used separate helper methods for each character (getOPattern, getPPattern, getSPattern).
- For every new letter, a new method must be added.
- Pattern logic is still scattered across multiple methods.
- No centralized data structure to manage multiple characters.

Problem Summary:
- Hard to scale when many characters are required.
- Pattern management is not centralized.
- Reusability is limited.


-------------------------------- UC7 IDEA --------------------------------

UC7 Solution:
- Create a CharacterPattern class to encapsulate:
  1. A character (e.g., 'O', 'P', 'S')
  2. Its 7-line banner pattern (String array)

- Store each character’s pattern as an object.
- Main method creates objects for required letters.
- Use loops and StringBuilder to assemble and print banner lines.

Meaning:
Character pattern data is separated from display logic and organized as objects.


-------------------------------- KEY CONCEPTS USED --------------------------------

1. Inner Static Class
   - A nested class defined inside an outer class.
   - Can be instantiated without creating an outer class object.
   - Used here to logically group CharacterPattern inside the banner application.

2. Instance Variables
   - Fields like 'character' and 'pattern'.
   - Hold the state of each CharacterPattern object.

3. Constructor
   - Initializes the character and its pattern.
   - Ensures object state is set at creation time.

4. Getter Methods
   - Provide controlled access to private fields.
   - Support encapsulation.

5. StringBuilder
   - Mutable class for efficient string concatenation.
   - Avoids multiple temporary String objects.

6. Array of Objects
   - Store multiple CharacterPattern objects.
   - Makes character management structured and scalable.

7. JavaDoc Comments / Annotations
   - Used for documenting classes and methods.
   - Improves readability and maintainability.


-------------------------------- OOP PRINCIPLES APPLIED --------------------------------

ENCAPSULATION:
- CharacterPattern class hides character data and pattern internally.

MODULARITY:
- Pattern storage is separated from banner rendering logic.

REUSABILITY / EXTENSIBILITY:
- New characters can be added by creating new objects without changing core logic.

ABSTRACTION:
- Main method interacts via getters without knowing internal pattern details.

IMMUTABILITY (Design Intent):
- Pattern data is set once via constructor and accessed through getters.

SINGLE RESPONSIBILITY PRINCIPLE:
- CharacterPattern class handles only character-pattern mapping.
- Main class handles banner display.

SEPARATION OF CONCERNS:
- Data representation and printing logic are clearly divided.


-------------------------------- HOW UC7 WORKS (HIGH LEVEL) --------------------------------

Step 1:
Define an inner static class CharacterPattern with fields and constructor.

Step 2:
Create utility methods or direct object instances for letters O, P, S.

Step 3:
Store CharacterPattern objects in an array.

Step 4:
Use nested loops:
- Outer loop → iterate rows (0 to 6)
- Inner loop → iterate characters and append patterns using StringBuilder

Step 5:
Print each constructed line.


-------------------------------- BENEFITS OF UC7 --------------------------------

1. Centralized Pattern Management
2. Easy to add new characters
3. Clean and organized structure
4. Better scalability
5. High maintainability
6. Professional OOP design
7. Reduced duplication
8. Clear separation of responsibilities


-------------------------------- OUTPUT --------------------------------

- Banner output remains identical to UC6.
- Visual structure does not change.
- Internal architecture becomes more structured and scalable.


-------------------------------- FINAL UC7 CONCLUSION --------------------------------

UC7 = UC6 + Object-Oriented Design + Centralized Pattern Management.

Structure: Object-based
Logic: Encapsulated in class
Output: Same
Maintainability: Very High
Scalability: Very High
Professional Quality: Excellent


-------------------------------- OVERALL UC PROGRESSION --------------------------------

UC2 -> '+' concatenation; basic, high memory overhead.
UC3 -> String.join(); improved string efficiency.
UC4 -> Array + Loop; modular and less repetitive.
UC5 -> Inline Array + Loop; concise and readable.
UC6 -> Helper Methods + Loop; abstraction and DRY principle.
UC7 -> Class + Objects; full OOP design with centralized pattern storage.


INTERVIEW ONE-LINE SUMMARY:
UC7 introduces a dedicated CharacterPattern class to encapsulate character-to-pattern mapping,
achieving scalable, reusable, and maintainable banner generation using core OOP principles.
*/

public class BannerApp {

    // ================= INNER STATIC CLASS =================
    static class CharacterPattern {
        private char character;
        private String[] pattern; // 7 lines

        // Constructor
        CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        // Getter
        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    // ================= UTILITY METHODS =================

    static CharacterPattern createO() {
        return new CharacterPattern('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        });
    }

    static CharacterPattern createP() {
        return new CharacterPattern('P', new String[]{
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        });
    }

    static CharacterPattern createS() {
        return new CharacterPattern('S', new String[]{
                " ***** ",
                "*     *",
                "*      ",
                " ***** ",
                "      *",
                "*     *",
                " ***** "
        });
    }

    // ================= MAIN METHOD =================
    public static void main(String[] args) {

        CharacterPattern o1 = createO();
        CharacterPattern o2 = createO();
        CharacterPattern p  = createP();
        CharacterPattern s  = createS();

        CharacterPattern[] letters = {o1, o2, p, s};

        // Build banner
        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();

            for (CharacterPattern cp : letters) {
                line.append(cp.getPattern()[row]).append(" ");
            }

            System.out.println(line.toString());
        }
    }
}
