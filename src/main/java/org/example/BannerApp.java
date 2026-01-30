package org.example;

import java.util.HashMap;
import java.util.Map;

/*
============================== UC8 – MAP + FUNCTION BANNER ==============================

UC8 Goal:
- Centralize character pattern storage.
- Use Map for fast lookup and retrieval.
- Build banner words by directly mapping characters to patterns.
- Maintain the same visual output as previous use cases.


---------------- WHY UC8? ----------------

In UC7:
- Character patterns were stored in objects.
- Multiple object creation was required.
- No direct lookup mechanism.
- Adding new characters required additional code changes.

UC8 Solution:
- Use HashMap for centralized storage.
- Key = Character
- Value = Pattern (String array)
- Enables fast and direct access.


---------------- KEY CONCEPTS ----------------

1. HashMap
   - Key-Value storage structure.
   - Provides constant-time retrieval.
   - Centralizes pattern management.

2. StringBuilder
   - Efficient string concatenation.
   - Reduces creation of temporary String objects.

3. Static Methods
   - Utility methods callable without object instantiation.

4. Nested Loops
   - Outer loop iterates rows (0–6).
   - Inner loop iterates characters in the word.


---------------- HOW UC8 WORKS ----------------

Step 1:
buildPatternMap() stores character patterns in the HashMap.

Step 2:
renderBanner("OOPS") iterates through the word.

Step 3:
Patterns are retrieved from the Map and concatenated.

Step 4:
Final banner lines are printed.


---------------- BENEFITS ----------------

Encapsulation:
- Pattern data is abstracted within the Map.

Modularity:
- Pattern creation and rendering logic are separated.

Reusability:
- Any word can be rendered using the same Map.

Scalability:
- Adding a new character requires only a single map.put() entry.

Cleaner Code:
- Reduces object creation and simplifies logic.


---------------- FINAL CONCLUSION ----------------

UC8 = UC7 + Java Collections Framework.

Structure: Map-based
Logic: Function-driven
Output: Unchanged
Maintainability: Very High
Scalability: Excellent


INTERVIEW ONE-LINE:
UC8 leverages HashMap for centralized character pattern lookup,
making banner generation scalable, reusable, and efficient.
*/


public class BannerApp {

    public static void main(String[] args) {

        Map<Character, String[]> patternMap = buildPatternMap();

        renderBanner("OOPS", patternMap);
    }

    // ================= BUILD MAP =================
    static Map<Character, String[]> buildPatternMap() {

        Map<Character, String[]> map = new HashMap<>();

        map.put('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        });

        map.put('P', new String[]{
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        });

        map.put('S', new String[]{
                " ***** ",
                "*     *",
                "*      ",
                " ***** ",
                "      *",
                "*     *",
                " ***** "
        });

        return map;
    }

    // ================= RENDER FUNCTION =================
    static void renderBanner(String word, Map<Character, String[]> map) {

        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                String[] pattern = map.get(ch);
                line.append(pattern[row]).append(" ");
            }

            System.out.println(line.toString());
        }
    }
}
