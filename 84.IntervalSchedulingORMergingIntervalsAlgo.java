/* ----------------------------------------------------------------------------  */
/*   ( The Authentic JS/JAVA CodeBuff )
 ___ _                      _              _ 
 | _ ) |_  __ _ _ _ __ _ __| |_ __ ____ _ (_)
 | _ \ ' \/ _` | '_/ _` / _` \ V  V / _` || |
 |___/_||_\__,_|_| \__,_\__,_|\_/\_/\__,_|/ |
                                        |__/ 
 */
/* --------------------------------------------------------------------------   */
/*    Youtube: https://youtube.com/@code-with-Bharadwaj                        */
/*    Github : https://github.com/Manu577228                                  */
/*    Portfolio : https://manu-bharadwaj-portfolio.vercel.app/portfolio      */
/* -----------------------------------------------------------------------  */

import java.io.*;
import java.util.*;

public class MergeIntervals {

    // Function to merge overlapping intervals
    public static List<int[]> mergeIntervals(int[][] intervals) {
        // Step 1: Sort intervals based on start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        System.out.println("After sorting:");
        for (int[] in : intervals) {
            System.out.println(Arrays.toString(in));
        }

        List<int[]> merged = new ArrayList<>();

        // Step 2: Iterate through intervals
        for (int[] interval : intervals) {
            // Step 3a: If merged is empty or current doesn't overlap
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval);
                System.out.println("No overlap, adding " + Arrays.toString(interval) +
                                   " → Merged List: " + toStringList(merged));
            } else {
                // Step 3b: Merge overlapping intervals
                merged.get(merged.size() - 1)[1] = Math.max(
                        merged.get(merged.size() - 1)[1], interval[1]);
                System.out.println("Overlapping " + Arrays.toString(interval) +
                                   ", merging → Merged List: " + toStringList(merged));
            }
        }

        return merged;
    }

    // Helper method to print List<int[]>
    public static String toStringList(List<int[]> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(Arrays.toString(list.get(i)));
            if (i != list.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        int[][] intervals = { {1, 3}, {2, 4}, {6, 8}, {7, 9} };

        System.out.println("Original Intervals:");
        for (int[] in : intervals) {
            System.out.println(Arrays.toString(in));
        }

        List<int[]> result = mergeIntervals(intervals);

        System.out.println("\nFinal Merged Intervals:");
        for (int[] r : result) {
            System.out.println(Arrays.toString(r));
        }
    }
}
