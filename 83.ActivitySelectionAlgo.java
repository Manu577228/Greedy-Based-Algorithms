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
/*    Portfolio : https://manu-bharadwaj-portfolio.vercel.app/portfolio        */
/* -----------------------------------------------------------------------  */

import java.io.*;
import java.util.*;

public class Main {
    
    // 🧩 Step 1: Function to perform Activity Selection
    public static List<int[]> activitySelection(int[] start, int[] finish) {
        
        // Combine start & finish into a single list of pairs
        List<int[]> activities = new ArrayList<>();
        for (int i = 0; i < start.length; i++) {
            activities.add(new int[]{start[i], finish[i]});
        }

        // Sort activities based on finish time (Greedy principle)
        activities.sort(Comparator.comparingInt(a -> a[1]));

        System.out.println("Sorted Activities (start, finish): ");
        for (int[] act : activities) {
            System.out.print("(" + act[0] + ", " + act[1] + ") ");
        }
        System.out.println();

        // Select the first activity initially
        List<int[]> selected = new ArrayList<>();
        selected.add(activities.get(0));

        int lastFinishTime = activities.get(0)[1];

        // Step 4: Iterate through remaining activities
        for (int i = 1; i < activities.size(); i++) {
            int[] current = activities.get(i);
            if (current[0] >= lastFinishTime) {
                selected.add(current);
                lastFinishTime = current[1];
            }
        }

        return selected;
    }

    public static void main(String[] args) throws Exception {
        // Example Input
        int[] start = {1, 3, 0, 5, 8, 5};
        int[] finish = {2, 4, 6, 7, 9, 9};

        // Step 5: Function Call
        List<int[]> selectedActivities = activitySelection(start, finish);

        // Step 6: Print Output
        System.out.println("\nSelected Activities (start, finish): ");
        for (int[] act : selectedActivities) {
            System.out.print("(" + act[0] + ", " + act[1] + ") ");
        }
        System.out.println();
    }
}
