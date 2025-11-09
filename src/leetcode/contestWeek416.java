package leetcode;

public class contestWeek416 {
    public long minNumberOfSeconds(int mountainHeight, int[] workerTimes) {
        long end = 1_000_000_000_00L;
        long start = 1;

        while (start < end) {
            long mid = start + (end - start) / 2;

            long height = cal(workerTimes, mid);

            if (height < mountainHeight) {
                start = mid + 1;
            } else {
                long height1 = cal(workerTimes, mid - 1);
                if (height1 >= mountainHeight) {
                    end = mid - 1;
                } else {
                    return mid;
                }
            }
        }
        return start;
    }
    public static long cal(int[] workerTimes, long t) {
        long result = 0;
        for (int workerTime : workerTimes) {
            double x = (Math.sqrt((1 + (double) (8 * t) / workerTime)) - 1) / 2;
            result += (long) Math.floor(x);
        }
        return result;
    }

//
//    public long validSubstringCount(String word1, String word2) {
//
//    }
}
