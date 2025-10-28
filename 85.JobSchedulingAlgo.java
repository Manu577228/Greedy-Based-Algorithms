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
/*    Github : https://github.com/Manu577228                                   */
/*    Portfolio : https://manu-bharadwaj-portfolio.vercel.app/portfolio       */
/* -----------------------------------------------------------------------  */

import java.io.*;
import java.util.*;

public class Main {

    // Step 1: Job class to store job details
    static class Job {
        String id;       // Job ID
        int deadline;    // Deadline of the job
        int profit;      // Profit if job is completed

        Job(String id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    // Step 2: Function to schedule jobs for maximum profit
    static int[] jobScheduling(Job[] jobs, int n) {
        // Sort jobs by profit in descending order
        Arrays.sort(jobs, new Comparator<Job>() {
            public int compare(Job a, Job b) {
                return b.profit - a.profit;
            }
        });

        // Find maximum deadline among all jobs
        int maxDeadline = 0;
        for (Job job : jobs) {
            if (job.deadline > maxDeadline) {
                maxDeadline = job.deadline;
            }
        }

        // Step 3: Create an array for scheduling
        String[] schedule = new String[maxDeadline + 1];
        Arrays.fill(schedule, "-1");

        int totalProfit = 0;

        // Step 4: Try to assign jobs in their latest possible slot
        for (int i = 0; i < n; i++) {
            for (int t = jobs[i].deadline; t > 0; t--) {
                if (schedule[t].equals("-1")) {
                    schedule[t] = jobs[i].id;
                    totalProfit += jobs[i].profit;
                    break;
                }
            }
        }

        // Step 5: Collect scheduled jobs
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= maxDeadline; i++) {
            if (!schedule[i].equals("-1")) {
                result.add(schedule[i]);
            }
        }

        // Step 6: Print results
        System.out.println("Scheduled Jobs: " + result);
        System.out.println("Total Profit: " + totalProfit);

        return new int[]{result.size(), totalProfit};
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // Example Input
        Job[] jobs = {
            new Job("A", 2, 100),
            new Job("B", 1, 19),
            new Job("C", 2, 27),
            new Job("D", 1, 25),
            new Job("E", 3, 15)
        };

        // Step 7: Call function
        jobScheduling(jobs, jobs.length);
    }
}
