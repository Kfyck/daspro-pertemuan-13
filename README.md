# jobsheet 11 

**Name:** Ilyasa Aghlazabarjad Saleksa  
**NIM:** 264107020234  
**Prodi:** Computer Science  
**Class:** TI-1I  

## Objective
1. Declare, instantiate, and initialize 2-dimensional arrays in Java.
2. Access and fill elements of a 2-dimensional array using row and column indices.
3. Process 2-dimensional arrays with nested loops, using both for and foreach.
4. Create 2-dimensional arrays whose rows have different lengths (*jagged arrays*).
5. Compute row averages and column averages in a real case study

## Experiment 1
```java
public class Cinema15 {
    public static void main(String[] args) {
        String [][] audience = new String [4][2];
        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";

        System.out.printf("%s \t %s\n", audience[0][0], audience[0][1]);
        System.out.printf("%s \t %s\n", audience[1][0], audience[1][1]);
        System.out.printf("%s \t %s\n", audience[2][0], audience[2][1]);
        System.out.printf("%s \t %s\n", audience[3][0], audience[3][1]);
    }
}
```
### Question
1. Must the elements of an array be filled in order, starting from index 0? Explain!
2. Temporarily comment out the line audience[3][1] = "Hana";, then compile and run again.
What is printed for row 4 now? Explain using the default values of arrays.
3. Restore the line you commented out in Question 2. Why is it important to fill every element
before the array is displayed?
4. Add the following code after Step 4. Explain the purpose of audience.length and
audience[0].length!
```java
1 System.out.println(audience.length);
2 System.out.println(audience[0].length);
3 System.out.println(audience[1].length);
4 System.out.println(audience[2].length);
5 System.out.println(audience[3].length);
```
5. Do audience[0].length, audience[1].length, audience[2].length, and audience[3].length
have the same value? Why?
6. Modify the code in Question 4 to display the length of every row using a for loop. Compile,
run, and observe the result.
```java
System.out.println(audience.length);

 for (int i = 0; i < audience.length; i++) {
 System.out.println("Length of row " + (i + 1) + ": " +
audience[i].length);
 }
```
7. Modify the code in Question 5 to display the length of every row using a foreach loop.
Compile, run, and observe the result.
```java
1 System.out.println(audience.length);
2
3 for (String[] rowAudience : audience) {
4 System.out.println("Row length: " + rowAudience.length);
5 }
```
8. Add code to display the names in row 3 (index 2) using a for loop. Compile, run, and
observe the result.
```java
1 System.out.println("Audience in row 3: ");
2
3 for (int i = 0; i < audience[2].length; i++) {
4 System.out.println(audience[2][i]);
5 }
```
9. Modify the code in Question 8 to use a foreach loop. Compile, run, and observe the result.
```java
1 System.out.println("Audience in row 3: ");
2
3 for (String name : audience[2]) {
4 System.out.println(name);
```
10. Modify the code in Question 9 to display the audience of every row. Use String.join(),
compile, run, and observe the result.
```java
1 for (int i = 0; i < audience.length; i++) {
2 System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ",
audience[i]));
3 }
```
11. In your opinion, what are the advantages and disadvantages of a foreach loop compared to
a for loop?
12. What is the maximum row index of the array audience? Where does this value come from?
13. What is the maximum column index of the array audience? Is it the same for every row?
14. What does String.join() do? Explain the parameters it receives
### Answer
1. No. The elements of an array do not have to be filled in order, starting from index 0.
Each element can be accessed directly using its row and column indexes. However, every index must be within the valid range of the array.
2. output:Gisel  null
- This happens because Java automatically initializes elements of a String array with null. Since the value "Hana" was not assigned, audience[3][1] remains null.
3. It is important to fill every element before displaying the array to ensure that the output contains the correct information. If an element is not initialized, Java displays its default value, which is null for a String array.
4. 
```java
System.out.println(audience.length);
System.out.println(audience[0].length);
System.out.println(audience[1].length);
System.out.println(audience[2].length);
System.out.println(audience[3].length);
```
- audience.length returns the number of rows in the 2D array.
- audience[0].length returns the number of columns in the first row.
- audience[1].length returns the number of columns in the second row.
- The same applies to the remaining rows.
5. Yes. All rows have the same length of 2 because the same array they from, This creates four rows, each containing two columns.
6. 
```java
System.out.println("Number of rows: " + audience.length);

for (int i = 0; i < audience.length; i++) {

    System.out.println("Length of row " + (i + 1)
        + ": " + audience[i].length);
}
```
7. 
```java
System.out.println("Number of rows: " + audience.length);

for (String[] rowAudience : audience) {

    System.out.println("Row length: "
        + rowAudience.length);
}
```
8. 
```java
System.out.println("Audience in row 3:");

for (int i = 0; i < audience[2].length; i++) {

    System.out.println(audience[2][i]);
}
```
9. 
```java
System.out.println("Audience in row 3:");

for (String name : audience[2]) {

    System.out.println(name);
}
```
10. 
```java
for (int i = 0; i < audience.length; i++) {

    System.out.println("Audience in row " + (i + 1)
        + ": " + String.join(", ", audience[i]));
}
```
11. The foreach loop has simpler syntax and makes code easier to read because it directly accesses every element without requiring an index.
However, it does not provide direct access to the element's index and is less suitable when an array element needs to be modified using its position.
12. The maximum row index is 3.
The array contains four rows, and Java array indexes start from 0.
13. The maximum column index is 1 because each row contains two columns.
Yes, it is the same for every row because all rows have the same length of 2.
14. String.join() combines multiple strings into one string using a specified delimiter.
## Experiment 2
```java
import java.util.Scanner;

public class CinemaWithScanner15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col;
        String name, choice;
        String[][] audience = new String[4][2];
        while (true) {
            System.out.print("Enter name: ");
            name = sc.nextLine();
            System.out.print("Enter row: ");
            row = sc.nextInt();
            System.out.print("Enter column: ");
            col = sc.nextInt();
            sc.nextLine();

            audience[row - 1][col - 1] = name;

            System.out.print("Add another audience member(y/n): ");
            choice = sc.nextLine();

        
            if (choice.equalsIgnoreCase("n")) {
                break;
            }
        }
        sc.close();
    }
}
```
### Question
![description](foto/Capture1.PNG)
### Answer
1. No. Elements can be filled in any order because each element can be accessed directly using its row and column indexes.
2. 
```java
import java.util.Scanner;

public class CinemaWithScanner15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[][] audience = new String[4][2];

        int choice;

        do {

            System.out.println("\n=== CINEMA MENU ===");
            System.out.println("1. Enter audience data");
            System.out.println("2. Show audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter row (1-4): ");
                    int row = sc.nextInt();

                    System.out.print("Enter column (1-2): ");
                    int col = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter audience name: ");
                    String name = sc.nextLine();

                    if (row >= 1 && row <= 4 &&
                        col >= 1 && col <= 2) {

                        audience[row - 1][col - 1] = name;

                        System.out.println("Data saved.");

                    } else {

                        System.out.println("Invalid seat.");
                    }

                    break;

                case 2:

                    System.out.println("\n=== AUDIENCE LIST ===");

                    for (int i = 0; i < audience.length; i++) {

                        for (int j = 0;
                             j < audience[i].length; j++) {

                            System.out.print(
                                (audience[i][j] == null
                                    ? "***" : audience[i][j])
                                + "\t"
                            );
                        }

                        System.out.println();
                    }

                    break;

                case 3:

                    System.out.println("Exiting program.");
                    break;

                default:

                    System.out.println("Invalid menu choice.");
            }

        } while (choice != 3);

        sc.close();
    }
}
```
3. 
```java
if (row >= 1 && row <= audience.length &&
    col >= 1 && col <= audience[row - 1].length) {

    audience[row - 1][col - 1] = name;

    System.out.println("Data saved.");

} else {

    System.out.println("Invalid row or column number.");
}
```
4. 
```java
boolean validSeat = false;

while (!validSeat) {

    System.out.print("Enter row (1-4): ");
    int row = sc.nextInt();

    System.out.print("Enter column (1-2): ");
    int col = sc.nextInt();
    sc.nextLine();

    if (row < 1 || row > audience.length ||
        col < 1 || col > audience[row - 1].length) {

        System.out.println("Invalid seat. Try again.");

    } else if (audience[row - 1][col - 1] != null) {

        System.out.println(
            "Seat already occupied. Choose another seat."
        );

    } else {

        System.out.print("Enter audience name: ");
        String name = sc.nextLine();

        audience[row - 1][col - 1] = name;

        System.out.println("Data saved.");

        validSeat = true;
    }
}
```
5.
```java
for (int i = 0; i < audience.length; i++) {

    for (int j = 0; j < audience[i].length; j++) {

        if (audience[i][j] == null) {
            System.out.print("***\t");
        } else {
            System.out.print(audience[i][j] + "\t");
        }
    }

    System.out.println();
}
```
## Experiment 3
```java
import java.util.Arrays;
public class Numbers15 {
    public static void main(String[] args) {
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];
        for(int i = 0; i < myNumbers.length; i++){
            System.out.print(Arrays.toString(myNumbers[i]));
        }
    }
}
```
### Question
![description](foto/image.png)
### Answer
1. Arrays.toString() converts the elements of a one-dimensional array into a readable String representation.
2. The output will display the memory reference of each inner array instead of displaying its actual elements. This happens because myNumbers is a two-dimensional array, meaning its elements are references to other arrays.
Arrays.toString() only converts the outer array into a String and does not recursively display the contents of its inner arrays.
3.
- Arrays.toString() displays the references of the inner arrays.
- Arrays.deepToString() displays the actual contents of all nested arrays.
- deepToString() is needed because it recursively processes nested arrays, making it suitable for displaying multidimensional arrays.
4. The default value of an integer array element in Java is 0.
5. 
```java
for (int i = 0; i < myNumbers.length; i++) {

    System.out.println("Length of row " + (i + 1)
        + ": " + myNumbers[i].length);
}
```
The result shows that each row has a different number of columns.

6. No. The length of an individual array cannot be changed after it has been instantiated.
However, in a jagged array, we can replace an existing row with a new array that has a different length.
7. The number of rows remains 3, while the length of the first row changes from 5 to 7.
This happens because the outer array still contains three row references, but the first reference now points to a new array with seven elements.
## Experiment 4
```java
import java.util.Scanner;
public class SIAKAD15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] scores = new int[4][3];
        for(int i = 0; i < scores.length; i ++){
            System.out.println("Enter scores student no. " + (i + 1) + ": ");
            double totalPerStudent = 0;

            for(int j = 0; j < scores[i].length; j++){
                System.out.print("Scores for course " + (j+1) + ": ");
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }
            System.out.println("Avarage score: " + totalPerStudent / scores[i].length);
        }
        System.out.println("\n===========================================================");
        System.out.println("avarage score of each course: ");

        for(int j = 0; j < scores[0].length; j++){
            double totalPerCourse = 0;

            for(int i = 0; i < scores.length; i++){
                totalPerCourse += scores[i][j];
            }
            System.out.println("Course " + (j + 1) + ": " + totalPerCourse / scores.length);
        }
    }
}
```
### Question
1. Why must totalScore be reset inside the outer loop, but highestAverage must not
What if the number of students and the number of courses change? Modify the SIAKAD
program so that both numbers can be decided while the program runs.
### Answer
1. The program should receive the number of students and courses through Scanner before creating the array.
The array size should be based on the values entered by the user.
```java

import java.util.Scanner;

public class SIAKAD15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = sc.nextInt();

        System.out.print("Enter number of courses: ");
        int numCourses = sc.nextInt();

        if (numStudents <= 0 || numCourses <= 0) {
            System.out.println("Invalid array size.");
            sc.close();
            return;
        }

        int[][] scores = new int[numStudents][numCourses];

        for (int i = 0; i < scores.length; i++) {

            System.out.println(
                "\nEnter scores for student no. " + (i + 1)
            );

            for (int j = 0; j < scores[i].length; j++) {

                System.out.print(
                    "Score for course " + (j + 1) + ": "
                );

                scores[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n=== STUDENT AVERAGES ===");

        for (int i = 0; i < scores.length; i++) {

            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {

                totalPerStudent += scores[i][j];
            }

            double average = totalPerStudent / scores[i].length;

            System.out.println("Student " + (i + 1)
                + " average: " + average);
        }

        System.out.println("\n=== COURSE AVERAGES ===");

        for (int j = 0; j < scores[0].length; j++) {

            double totalPerCourse = 0;

            for (int i = 0; i < scores.length; i++) {

                totalPerCourse += scores[i][j];
            }

            double average = totalPerCourse / scores.length;

            System.out.println("Course " + (j + 1)
                + " average: " + average);
        }

        sc.close();
    }
}
```
## Assignment
### Assignment 1
```java
import java.util.Scanner;
public class assigment1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] survey = new int[10][6];

        double totalScore = 0;

        System.out.println("===== SURVEY INPUT =====");

        for (int i = 0; i < survey.length; i++) {
            System.out.println("\nRespondent " + (i + 1));
            for (int j = 0; j < survey[i].length; j++) {
                int score;
                do {
                    System.out.print("Question " + (j + 1) + " (1-5): ");
                    score = sc.nextInt();
                    if (score < 1 || score > 5) {
                        System.out.println("Invalid score! Enter 1-5.");
                    }

                } while (score < 1 || score > 5);

                survey[i][j] = score;
                totalScore += score;
            }
        }

        System.out.println("\n===== AVERAGE PER RESPONDENT =====");

        for (int i = 0; i < survey.length; i++) {
            int sum = 0;

            for (int j = 0; j < survey[i].length; j++) {
                sum += survey[i][j];
            }

            double average = (double) sum / survey[i].length;

            System.out.println("Respondent " + (i + 1) + ": " + average);
        }

        System.out.println("\n===== AVERAGE PER QUESTION =====");

        for (int j = 0; j < survey[0].length; j++) {
            int sum = 0;

            for (int i = 0; i < survey.length; i++) {
                sum += survey[i][j];
            }

            double average = (double) sum / survey.length;

            System.out.println(
                "Question " + (j + 1) + ": " + average
            );
        }

        double overallAverage = totalScore / (survey.length * survey[0].length);
        System.out.println("\n===== OVERALL AVERAGE =====");
        System.out.println("Overall Average: " + overallAverage);

        sc.close();
    }
}
```
## reflection
1. Name two real-world situations that can be modeled with a 2-dimensional array, and
explain what the rows and columns represent.
2. What is the main difference between a square 2-dimensional array and a jagged array?
Give one example use case for each.
3. In which part of this jobsheet did you make index mistakes most often? How can you
prevent them?
### answer
1. student grade management system, cinema seting management system
2. A square 2-dimensional array has the same number of rows and columns, while a jagged array has rows with different numbers of columns.
Examples:
- Square array: A 3 × 3 matrix used in mathematical calculations or board games.
- Jagged array: A student attendance system where different classes have different numbers of students.
3. The most common index mistakes occurred when accessing elements in a 2-dimensional array, especially when confusing row indexes with column indexes or using indexes outside the valid range.
These mistakes can be prevented by remembering that Java array indexes start from zero, checking array dimensions using .length, and using nested loops with the correct row and column limits.
