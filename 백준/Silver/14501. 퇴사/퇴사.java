import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] time = new int[n];
        int[] pay = new int[n];
        int[] dp = new int[n + 1];

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            time[i] = Integer.parseInt(st.nextToken());
            pay[i] = Integer.parseInt(st.nextToken());
        }

        for (int day = n - 1; day >= 0; day--) {
            dp[day] = dp[day + 1];

            int end = day + time[day];
            if (end <= n) {
                dp[day] = Math.max(dp[day], pay[day] + dp[end]);
            }
        }

        System.out.println(dp[0]);
    }
}