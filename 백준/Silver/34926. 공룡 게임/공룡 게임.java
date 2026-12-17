import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        
        char[] map = br.readLine().toCharArray();
        boolean[] canReach = new boolean[N];
        canReach[0] = true;
        
        for(int i = 0; i < N; i++) {
            if(!canReach[i]) continue;
            
            if(i+1 < N && map[i+1] == '_') canReach[i+1] = true;
            if(i+K < N && map[i+K] == '_') canReach[i+K] = true;
        }
        
        System.out.println(canReach[N-1] ? "YES" : "NO");
        
    }
}