import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        long a = 0;
        long b = 0;
        
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            st.nextToken(); st.nextToken();
            int p = Integer.parseInt(st.nextToken());
            
            long c = Math.max(b, a + p);
            a = b; b = c;
        }
        
        System.out.println(b);
    }
}