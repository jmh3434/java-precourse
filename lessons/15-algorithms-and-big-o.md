# Algorithms and Big O

As you are developing applications in the future, you must keep in mind time complexity. 

#### Birds vs Humans

In 2009, A pigeon carrying a flash drive stick raced against the area’s fastest internet in South Africa to send a large file. 

Winston the pigeon, took 68 minutes to carry a USB stick 60 miles all because workers wanted to prove how slow wifi was. 

**How did the pigeon win the race?**

Speed matters, and it matters even more at scale! 

Winston the pigeon won the race because large files take a long time to send over slow internet!

Optimization is key.

That's where Big O comes in with computer algorithms. 

#### Variables Introduced

| Notation | Name | Example |
| --- | --- | --- |
| O(1) | Constant | Reading one item from an array |
| O(log n) | Logarithmic | Binary search |
| O(n) | Linear | Looping through an array once |
| O(n²) | Quadratic | Bubble sort |

-   **O(1) —** Constant Time: it only takes a single step for the algorithm to accomplish the task.
-   **O(log n) —** Logarithmic Time: The number of steps it takes to accomplish a task are decreased by some factor with each step.
-   **O(n) —** Scales Linearly Linear Time: The number of steps required are directly related (1 to 1). twice amount of data = twice amount of time
-   **O(n²) —** Quadratic Time: The number of steps it takes to accomplish a task is square of n.
-   **O(C^n) —** Exponential: The number of steps it takes to accomplish a task is a constant to the n power (pretty large number).

#### Rules

1.   If you have two different steps in your algorithm, you add up those steps
     -   O(a), O(b) = O(a+b)
2.   Drop constants 
3.   If you have different inputs, use different variables
4.   Drop non-dominant terms
     -   O(n+n^2) → O(n^2)

## Bubble Sort

Take a look at the following visualization of Bubble Sort Sorting Algorithm : https://www.cs.usfca.edu/~galles/visualization/ComparisonSort.html. 

Algorithm visualizations are a great way to compare algorithms! 

Bubble Sort is the simplest sorting algorithm that works by repeatedly swapping the adjacent elements if they are in wrong order.

This simplicity comes at a price! Bubble Sort is quite slow.

Bubble sort has an average and worst-case running time of **O(n²)**, so in most cases, a faster algorithm is more desirable.

## Quick Sort Example

Quick Sort is popular and efficient way to sort numbers!

Let's take an array of integers

```
[12,2,3,13,19]
```

We pick one element to be the pivot element

We will pick the pivot element randomly for now

We walk through the array, and swap elements around so that the elements less than the pivot, come before all elements bigger than it 

We get a natural division in the array from this.

Then we repeat this process to the left portion and right portion of the array

We do this over and over again until its **sorted**

#### Let's take a closer look

```
[15,3,9,8,5,2,7,1,6]
```

Pick a pivot point randomly - let's say 7

Then we walk through the array

-   from left to right, swapping elements if they are out of order
-   Right to left, swapping elements if they are out of order

Every element less than 7 should be before every element greater than 7

![Quick sort: pivot, left and right pointers](../images/quicksort.png)

First we have 6 and 15

-   6 is smaller than 7 and 15 is bigger than 7  - these should be swapped!
-   Move the left pointer until we find an element that should be on the other side

```
[6,3,9,8,5,2,7,1,15]
```

Then, let's move the left pointer until we find an element that should be on the other side.

We do this same thing for the right!

-   9 and 1, those should be swapped as well.

```
[6,3,1,8,5,2,7,9,15]
```

-   2 and 8, those should be swapped!

```
[6,3,1,2,5,8,7,9,15]
```

#### We did it!

Now, we have an arrangement such that everything smaller than the pivot is on the left, and everything bigger than the pivot is on the right side. 

Now, we just do quick sort on these two halves

Here's the left side:

```
[6,3,1,2,5]
```

-   let's pick a random pivot 

![Quick sort: after the first partition](../images/quicksort_half.png)

-   Once again, we have the left and right pointer

We move the left pointer over until we have something that should be on the other side of 3. 

We move the right pointer over until we find something that should be swapped. 

-   6 and 2 should be swapped!

As we continue to move the left pointer over, we realize that we are good on this side!

#### Where are we now?

We currently have three sections:

`[2,3,1]` `[6,5]` `[8,7,9,15]`

We move our focus to the left side: `[2,3,1]`

![Quick sort: the left half](../images/quick_sort_left_half.png)

-   we swap 3 and 1!

we are left with `[2,1,3]`, and we are actually done with this part. 

Now we have the following sorted:

`[2,1]` `[3]` `[6,5]` `[8,7,9,15]`

-   Eventually we will wind up with a sorted array!

#### How efficient is this sorting algorithm?

#### The Good Case

Ideally, we are dividing the array in half each time - that depends on how we pick our pivot

-   we would ideally pick the median as the pivot

In this case we get O(nlogn)

-   each element gets quicksort called on it log(n) times
-   So there are n elements, and they go through log(n) swaps
-   It will take O(nlogn) time overall (Average)

#### Worst Case

In the bad case: 

-   we always pick a very terrible pivot (the very first element in the array)
-   then we have n^2 as our Big O

### Coding Quick Sort

```java
import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        Integer[] integerArray = new Integer[] { 12, 13, 24, 10, 3, 6, 90, 70 };
        quickSort( integerArray, 0, integerArray.length - 1 ); // sort with quicksort
        System.out.println(Arrays.toString(integerArray)); // check our results!
    }
    public static void quickSort(Integer[] array, int low, int high) {
        if (array == null || array.length == 0){ //check for empty or null array
            return;
        }
        if (low >= high){
            return;
        }

        int middle = low + (high - low) / 2; //Get the pivot element from the middle of the list
        int pivot = array[middle];

        int i = low; // make left < pivot
        int j = high; // make right > pivot

        while (i <= j) {

            while (array[i] < pivot) { // Keep checking until all values on the left side array are lower than pivot
                i++;
            }
            while (array[j] > pivot) { // Keep checking until all values on the right side array are greater than pivot
                j--;
            }
            //Now compare values from both side of lists to see if they need swapping
            //After swapping move the iterator on both lists
            if (i <= j) {
                swap (array, i, j);
                i++;
                j--;
            }
        }
        // recursively sort the  two sub arrays (same operation as above)
        if (low < j){
            quickSort(array, low, j);
        }
        if (high > i){
            quickSort(array, i, high);
        }
    }
    public static void swap (Integer array[], int x, int y) {
        int temp = array[x];
        array[x] = array[y];
        array[y] = temp;
    }
}
```

## Palindrome Assignment

To get your hands dirty, write a Java program that searches for words that are **palindromes**

Hint: Use **recursion** if you'd like!

**Your output should look like this:**

```
Enter the String for check:
codingissomuchfun
codingissomuchfun is not a palindrome
```

```
Enter the String for check:
racecar
racecar is a palindrome
```

## Merge Sort Assignment - Optional

Just like QuickSort, **Merge Sort** is an algorithm where we divide and conquer! 

Merge Sort divides the input array into two halves, calls itself for the two halves, and then merges the two sorted halves. The merge() function is used for merging two halves

Optional Assignment: 

1.   Implement Merge Sort in Java and upload your code

---

[Previous: Observer-Observable Pattern](14-observer-observable-pattern.md) | [All lessons](../README.md) | [Next: Decision Making](16-decision-making.md)
