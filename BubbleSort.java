import java.util.Arrays;
import java.util.Random;

public class BubbleSort {

    //to generate an array of random integers within specified bounds
    private static int[] generateRandomArray(int size, int min, int max) {
        //validate inputs
        if (size < 0) throw new IllegalArgumentException("size must be non-negative");
        if (min > max) throw new IllegalArgumentException("min cannot be greater than max");

        Random rng = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rng.nextInt((max - min) + 1) + min;
        }
        return arr;
    }

    //bubble sort with optimizations and logging
    private static Stats bubbleSortOptimized(int[] arr) {
        int n = arr.length;
        long innerIterations = 0; //counts total inner-loop comparisons attempted
        long swaps = 0; //counts total swaps
        boolean swapped;

        //tracking the last swap position to reduce the range of subsequent passes
        int newN;

        do {
            swapped = false; //assume sorted until a swap happens
            newN = 0; //reset boundary each pass

            //classic inner loop but only up to n-1
            for (int j = 1; j < n; j++) {
                innerIterations++; //log this comparison attempt

                if (arr[j - 1] > arr[j]) { //out of order, swap
                    int tmp = arr[j - 1];
                    arr[j - 1] = arr[j];
                    arr[j] = tmp;
                    swaps++;
                    swapped = true; //array not yet sorted
                    newN = j; //elements after j are already in correct relative order
                }
            }

            //shrink the outer boundary to the last swap position
            n = newN; //everything after newN is already sorted
        } while (swapped); //stop early if no swaps were made in a pass

        return new Stats(innerIterations, swaps);
    }

    //simple record-like helper to hold logging stats
    private static class Stats {
        final long innerIterations;
        final long swaps;
        Stats(long innerIterations, long swaps) {
            this.innerIterations = innerIterations;
            this.swaps = swaps;
        }
    }
    public static void main(String[] args) {
        //configuration
        int size = 20; //array length
        int min = 0;   //inclusive lower bound
        int max = 99;  //inclusive upper bound

        int[] data = generateRandomArray(size, min, max); //create random data
        System.out.println("\nOriginal array:");
        System.out.println(Arrays.toString(data));

        //copy if the original order must be preserved elsewhere
        int[] toSort = Arrays.copyOf(data, data.length); //work on a copy

        Stats stats = bubbleSortOptimized(toSort); //sort with logging
        System.out.println("\nSorted array:");
        System.out.println(Arrays.toString(toSort));

        //print logging info
        System.out.println("\nMetrics:"); //performance metrics
        System.out.println("\nInner loop iterations: " + stats.innerIterations); //the number of comparisons attempted
        System.out.println("Swaps: " + stats.swaps); //the number of actual swaps made
    }
}
