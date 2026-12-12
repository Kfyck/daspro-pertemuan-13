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
1. Identify the mismatches in the initial output, and at least two fixes needed to produce a
nested triangle pattern.
2. Explain the roles of the variables i and j. Why must the value of j be reset to 0 in every
iteration of the outer loop? What happens if j is not reset?
3. Explain the changes to the initialization, the condition, and the update of the outer loop
that are needed to form the inverted triangle.
### Answer
1. The outer loop starts at i = 0, causing an empty first row.,The outer loop uses i <= n, causing \(n+1\) iterations.,There is no System.out.println(); after the inner loop, so all stars appear on one line.
2. i controls the current row number.j counts the stars printed in the current row.j must be reset to 0 so each row starts counting stars from the beginning.
3. For the inverted triangle, initialize i to n, use the condition i >= 1, and decrease i by one after every row. This makes the number of stars decrease from n to 1.
## Experiment 4
```java
import java.util.Scanner;

public class GroupScore15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of groups : ");
        int numGroups = sc.nextInt();
        System.out.print("Enter the number of graders: ");
        int numGraders = sc.nextInt();
        if (numGroups <= 0 || numGraders <= 0) {
            System.out.println("Groups and graders must be > 0.");
        } else {
            int grupNo = 1;
            double highestAverage = -1;
            int bestGroup = 0;
            while(grupNo <= numGroups){
                System.out.println("Group" + grupNo);
                double totalScore = 0;
                for (int j = 1; j <= numGraders; j++) {
                    int score;
                    do {
                        System.out.print(" Score from Grader " + j + ": ");
                         score = sc.nextInt();
                        if (score < 0 || score > 100) {
                             System.out.println(" Score must be 0-100. Retry!");
                        }
                    } while (score < 0 || score > 100);
                    totalScore += score;
                }
                double averageScore = totalScore / numGraders;
                System.out.println("Group " + grupNo + ": average score = " + averageScore);
                if (averageScore > highestAverage) {
                    highestAverage = averageScore;
                    bestGroup = grupNo;
                }
                grupNo++;
            }
            System.out.println("==============================");
            System.out.println("Best group : " + bestGroup);
            System.out.println("Highest average : " + highestAverage);
        }
    }
}
```
### Question
1. Why must totalScore be reset inside the outer loop, but highestAverage must not
be reset for each group?
2. For 3 groups and 2 graders (without any invalid input), how many times is the body of the
FOR loop executed in total?
3. What happens if totalScore is declared as int and the average is calculated using
integer division? Give an example of values.
4. Why is highestAverage given the initial value -1 rather than 0? Give an example of
input that produces a wrong result if the initial value were 0.
5. This program has three levels of loops. Name each type of loop and its role.
### Answer
1. totalScore must be reset to 0 for every group because it stores only the scores of the current group. highestAverage must retain its value so the program can compare the average of each new group against the highest average found so far.
2. 6 times, because each of the 3 groups receives scores from 2 graders.
3. Integer division discards the decimal part of the result. For example, if the scores are 80 and 81 The correct average is 80.5, but integer division produces 80.
4. The initial value of -1 ensures that the first group's average is recorded even if every group receives a score of 0. If highestAverage starts at 0 and all groups receive 0, the condition averageScore > highestAverage is never true.
5. Outer WHILE loop: Processes each group. Middle FOR loop: Processes each grader's score for the current group. Inner DO-WHILE loop: Repeats score input until a valid score between 0 and 100 is entered.
## Assignment
### Assignment 1
```java
import java.util.Scanner;
public class Task1_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int totalNum = 0;

        for(int i = 1; i <= n; i++ ){
            for(int j = 1; j <= i; j++ ){
                if(j > 1){
                    System.out.print(" ");
                }
                System.out.print(j);
                totalNum++;
            }
            System.out.println();
        }
        System.out.println("Total number: " + totalNum);
        sc.close();
    }
}
```
### Assignment 2
```java
import java.util.Scanner;
public class Task2_15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int totalNum = 0;

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
            int result = i * j;
            System.out.printf("%4d", result);
            totalNum += result;
            }
            System.out.println();
        }
        System.out.print("Total of all number: " + totalNum);
    }
}
```
### Assignment 3
```java
import java.util.Scanner;
public class Task3_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of store: ");
        int storenum = sc.nextInt();

        if(storenum < 1){
            System.out.println("The number of store at least  1");
        }else{
            int totalItem = 0;
            int maxItem = -1;
            int bestStore = 1;
            for(int store = 1; store <= storenum; store++){
                System.out.print("Enter the number of customer " + store +": ");
                int cusStore = sc.nextInt();
                while(cusStore < 0){
                    System.out.println("Number of customer cannot be negative");
                    cusStore = sc.nextInt();
                }

                int item = 0;

                for(int cust = 1; cust <= cusStore; cust++){
                    System.out.print("Enter the number of item for customer " + cust +": ");
                    int sItem = sc.nextInt();
                    while(sItem < 0){
                        System.out.println("Number of item cannot be negative");
                        sItem = sc.nextInt();
                    }
                    item += sItem;
                }

                System.out.println("store " + store + "-customer: " + cusStore + ", total item " + item);
                
                totalItem += item;

                if(item > maxItem){
                    maxItem = item;
                    bestStore = store;
                }

            }
            System.out.println("===============================");
            System.out.println("Total item accros all store: " + totalItem);
            System.out.println("Store with the most item: " + bestStore);

           
        }
        sc.close();

    }
}
```
