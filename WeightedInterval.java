/******************************************************************************

 CMSC 301: Weighted Interval Scheduling - Dynamic Programming Demo
 Prof Emma Benser

This program assumes the worst case in terms of the overlap between jobs in the input schedule
 to the weighted interval scheduling problem, where each job overlaps with its adjacent jobs.

 For example:

 Job 1   |------|
 Job 2        |------|
 Job 3             |------|
 Job 4                  |------|
 Time -------------------------------------->

 Therefore, we simply create an array of positive integer values V[] as input, where
 V[i] represents the value of job i, and no consecutive jobs i, i+1 can be included
 in the valid optimal solution.

 *******************************************************************************/
import java.util.Random;
import java.util.Arrays;

public class WeightedInterval
{
    // Array of job values
    static int[] V = {}; // by default initialized to an empty array representing a schedule with 0 jobs

    // Random input schedule will have job values between 1 and VAL_MAX
    static int VAL_MAX = 100;

    // The following two methods both solve the weighted interval scheduling problem
    // as defined at the top of this file.

    // They take as input a job index, and return
    // the maximum total value possible for any valid combination of jobs up to that
    // index in the schedule (assumes the input schedule is already sorted by finish time)


    // BRUTE FORCE
    public static int WeightedIntervalBF(int j){

        // Base case: the first 0 jobs have a maximum total value of 0
        if(j <= 0) {
            return 0;
        }
        else {
            return Math.max(V[j] + WeightedIntervalBF(j-2), WeightedIntervalBF(j-1));
        }
    }

    // DYNAMIC PROGRAMMING
    // Additionally takes as input cached subproblem results in array M
    public static int WeightedIntervalDP(int j, int[] M){

        // Base case: the first 0 jobs have a maximum total value of 0
        if(j <= 0) {
            return 0;
        }

        // If M[j] > 0, then the subproblem for the max value for jobs up through j has already been solved
        // and cached at M[j]
        else if (M[j] > 0) {
            return M[j];
        }

        // Else, M[j] is currently 0. Update M[j] with the result of the subproblem for jobs through index j,
        // then return M[j]
        else {
            M[j] = Math.max(V[j] + WeightedIntervalDP(j-2, M), WeightedIntervalDP(j-1, M));
            return M[j];
        }
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please specify an array size");
        } else {

            // Get array size from command line argument
            int size = Integer.parseInt(args[0]);
            System.out.println("---------------------------------------------");

            // Set up input array of given size
            V = new int[size];

            // Populates arrays with random integers between the values of 0 and 100
            Random rand = new Random();
            for (int i = 0; i < size; i++){
                V[i] = rand.nextInt(VAL_MAX) + 1; // +1 so that random values are between [1, VAL_MAX] inclusive
            }


            //System.out.print("V: ");
            //for(int num:V) System.out.print(num + ", ");
            //System.out.println();

            // Measuring time in milliseconds
            long start = System.currentTimeMillis();

            // Create empty array M[] to cache results of subproblems
            int[] M = new int[size];
            // Calling dynamic programming method
            int dp = WeightedIntervalDP(size -1, M);

            // Calculating running time of dynamic programming solution
            long now = System.currentTimeMillis();
            long running_time_dp = (now - start);

            System.out.println("Dynamic Programming Solution found " + dp + " max value for input size " + size + " in " + running_time_dp * .001 + " seconds");

            // Measuring time in milliseconds (e.g., edu.princeton.cs.algs4.Stopwatch)
            start = System.currentTimeMillis();

            // Calling printUnion method
            int bf = WeightedIntervalBF(size - 1);

            // Printing running time of printUnionN
            now = System.currentTimeMillis();
            long running_time_bf = (now - start);



            System.out.println("Brute Force Solution found " + bf + " max value for input size " + size + " in " + running_time_bf * .001 + " seconds");
        }
    }

}