import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

//체스판 다시칠하기 백준 1018
public class baekjoon1018 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        char[][] board = new char[N][M];
        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            for (int j = 0; j < M; j++) {
                board[i][j] = line.charAt(j);
            }
        }

        int minPaint = Integer.MAX_VALUE;

        for (int row = 0; row <= N - 8; row++) {
            for (int col = 0; col <= M - 8; col++) {
                int repaint1 = 0; // 왼쪽 위가 'W'인 경우
                int repaint2 = 0; // 왼쪽 위가 'B'인 경우

                for (int i = 0; i < 8; i++) {
                    for (int j = 0; j < 8; j++) {
                        char current = board[row + i][col + j];

                        // (i + j)가 짝수면 시작 색과 같아야 하고,
                        // 홀수면 반대 색이어야 함
                        if ((i + j) % 2 == 0) {
                            // 시작이 W
                            if (current != 'W')
                                repaint1++;
                            // 시작이 B
                            if (current != 'B')
                                repaint2++;
                        } else {
                            // (짝수 자리 다음은 반대 색)
                            if (current != 'B')
                                repaint1++;
                            if (current != 'W')
                                repaint2++;
                        }
                    }
                }

                int best = Math.min(repaint1, repaint2);
                minPaint = Math.min(minPaint, best);
            }
        }

        System.out.println(minPaint);
    }
}