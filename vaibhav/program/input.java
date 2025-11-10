// This small program reads an integer (age) and then a full line (name) from the console.
// The comments below explain each part and, in particular, why we call nextLine() after nextInt().

import java.util.Scanner; // Scanner is in java.util

/*
 Notes on naming:
 - By Java convention, class names usually start with an uppercase letter (e.g., Input).
 - The program will still run with the class name `input`, but following conventions
      makes code clearer when working with others.
*/
public class input {
          // These are simple static fields to hold the inputs for demonstration.
          // In real programs it's often better to avoid unnecessary static state.
          static String name;
          static int age;

          public static void main(String[] args) {
                    // Create a Scanner that reads from standard input (the console)
                    Scanner sc = new Scanner(System.in);

                    // Prompt the user for an integer and read it using nextInt().
                    // nextInt() reads the integer token but does NOT consume the trailing newline
                    // left in the input buffer when the user presses Enter. That leftover newline
                    // is still waiting to be read by the next Scanner method that reads lines.
                    System.out.println("ENTER ANY number(integer):");
                    age = sc.nextInt();

                    /*
                     Why call sc.nextLine() here?

                     - When the user types, for example: 42<Enter>
                          nextInt() will consume the characters '4' and '2' (the integer token),
                          but it stops before the newline character produced by Enter.
                     - The newline (\n) remains in the input buffer.
                     - If we immediately call nextLine() to read the user's name, nextLine()
                          will read that leftover newline as an empty string and return "".
                     - To avoid that, we call sc.nextLine() once to consume the leftover newline
                          after nextInt(), then call nextLine() again to read the actual name input.

                     Alternative approaches:
                     1) Read the entire line and parse the integer yourself:
                              String line = sc.nextLine();
                              age = Integer.parseInt(line.trim());
                              This avoids mixing token-based (nextInt/next) and line-based (nextLine)
                              calls and is often easier to reason about.

                     2) Use sc.next() to read a single token (word) for name if you only need one word.
                              But sc.next() does not read spaces, so it won't read a multi-word name.
                    */
                    sc.nextLine(); // consume the leftover newline after nextInt()

                    // Now prompt for the name. Because we consumed the leftover newline above,
                    // this nextLine() will correctly wait for the user to type their name.
                    System.out.println("ENTER YOUR NAME:");
                    name = sc.nextLine(); // reads the full line (may include spaces)

                    // Output the results
                    System.out.println("YOUR AGE IS: " + age);
                    System.out.println("YOUR NAME IS: " + name);

                    // Close the scanner to release the underlying resource (standard input).
                    // Note: Closing System.in is often unnecessary in small programs and can
                    // make further reads from System.in impossible; for short scripts it's fine.
                    sc.close();
          }
}
