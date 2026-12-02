import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 2 * n; i++) {
            char[] line = new char[4 * n + 2];
            Arrays.fill(line, ' ');

            int r = Math.min(i + 1, 2 * n - i);

            line[2 * n - 1 - i] = '*';
            line[3 * n + 1 - r] = '*';
            line[3 * n + 1 + r] = '*';

            sb.append(line).append('\n');
        }

        System.out.print(sb);
    }
}