import java.io.*;
import java.util.*;

class Main {
    final static int[] dx = {-1, 1, 0, 0};
    final static int[] dy = {0, 0, -1, 1};
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        int T = Integer.parseInt(br.readLine());
        
        for(int tc = 1; tc <= T; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int M = Integer.parseInt(st.nextToken());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            
            boolean[][] board = new boolean[M][N];
            
            for(int i = 0; i < K; i++) {
                st = new StringTokenizer(br.readLine());
                int X = Integer.parseInt(st.nextToken());
                int Y = Integer.parseInt(st.nextToken());
                
                board[X][Y] = true;
            }
            
            
            Queue<int[]> queue = new ArrayDeque<>();
            int count = 0;
            
            for(int i = 0; i < M; i++) {
                for(int j = 0; j < N; j++) {
                    if(!board[i][j]) continue;
                    
                    count++;
                    queue.offer(new int[] {i, j});
                    board[i][j] = false;
                    
                    while(!queue.isEmpty()) {
                        int[] cur = queue.poll();
                        
                        for(int d = 0; d < 4; d++) {
                            int nx = cur[0] + dx[d];
                            int ny = cur[1] + dy[d];
                            
                            if(nx < 0 || nx >= M || ny < 0 || ny >= N) continue;
                            if(!board[nx][ny]) continue;
                            
                            board[nx][ny] = false;
                            queue.offer(new int[]{nx, ny});
                        }
                    }
                }
            }
            sb.append(count).append('\n');
        }
        
        System.out.print(sb);
    }
}