import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

//나중에 이해하고 풀어야한다.. 빅오문제인데 하나도 모르겠음
public class baekjoon24313 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // a1, a0 입력 받기
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a1 = Integer.parseInt(st.nextToken());
        int a0 = Integer.parseInt(st.nextToken());

        // c 입력
        int c = Integer.parseInt(br.readLine().trim());

        // n0 입력
        int n0 = Integer.parseInt(br.readLine().trim());

        // 조건 검사
        if (a1 * n0 + a0 <= c * n0 && a1 <= c) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }
    }
}