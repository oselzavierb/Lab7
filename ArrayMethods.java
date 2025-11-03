import java.util.Arrays;

/**
 * Using the given UML to create a class called ArrayMethods
 *
 * @author Osel Belgica, oselzavierb@gmail.com
 * @since 11/1/2025
 * @version 1.0
 */
public class ArrayMethods {
    private int[] myArray = {7,8,8,3,4,9,8,7};

// Methods

/**
 * Counts the number of elements in the array.
 * @return number of values in myArray.
 */
public int count() {
    int counter = 0;
    for (int num : myArray) {
        counter++;
    }
    return counter;
}

/**
 * Calculates the sum of the array.
 * @return sum of myArray.
 */
public int sum() {
    int total = 0;
    for (int num : myArray) {
        total += num;
    }
    return total;
}

/**
 * Calculates the average of the array.
 * @return average using double.
 */
public double average() {
    return (double) sum() / count();
}

/**
 * Finds maximum value in array.
 * @return largest value in myArray.
 */
public int findMax() {
    int max = myArray[0];
    for (int num : myArray) {
        if (num > max) {
            max = num;
        }
    }
    return max;
}

/**
 * Finds the index of the maximum value in the array.
 * @return the index of the largest integer.
 */
public int findIndexOfMax() {
    int max = myArray[0];
    int indexOfMax = 0;
    for (int i = 1; i < myArray.length; i++) {
        if (myArray[i] > max) {
            max = myArray[i];
            indexOfMax = i;
        }
    }
    return indexOfMax;
}

/**
 * prints an int array, nicely formatted
 * @param inArray int array to print
 */
public void print(int[ ] inArray)
{
System.out.print("{");
int i;
// print elements before the last, separated by commas
for (i = 0; i < inArray.length - 1; i++)
System.out.print(inArray[i] + ", ");
// print last element. Careful here to handle length 0
if (inArray.length > 0)
System.out.print(inArray[i]);
System.out.println("}");
}
}