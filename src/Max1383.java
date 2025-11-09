import java.util.Arrays;
import java.util.PriorityQueue;

public class Max1383 {
    //https://leetcode.com/problems/maximum-performance-of-a-team/
    /*
    You are given two integers n and k and two integer arrays speed and efficiency both of length n. There are n engineers numbered from 1 to n. speed[i] and efficiency[i] represent the speed and efficiency of the ith engineer respectively.

Choose at most k different engineers out of the n engineers to form a team with the maximum performance.

The performance of a team is the sum of its engineers' speeds multiplied by the minimum efficiency among its engineers.

Return the maximum performance of this team. Since the answer can be a huge number, return it modulo 109 + 7.
     */
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        long res=-1,sum=0;

        int[][] pair = new int[n][2];
        for(int i=0;i<n;i++) {
            pair[i][0]=speed[i];
            pair[i][1]=efficiency[i];
        }
        Arrays.sort(pair,(a,b)->b[1] - a[1]);
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int[] p : pair){
            sum += p[0];
            pq.offer(p[0]);
            if(pq.size()>k) sum -= pq.poll();
            res=Math.max(res,sum*p[1]);
        }
        return (int)(res%((int)1e9+7));
    }
}

