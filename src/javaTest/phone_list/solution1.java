package src.javaTest.phone_list;

import java.util.Arrays;

class solution1 {
    public boolean solution(String[] phone_book) {
        // 1. phone_book 정렬
        Arrays.sort(phone_book);
        // System.err.println(Arrays.toString(phone_book));
        // System.out.println(phone_book.length);
        // 2. 1중 lope를 돌면서 앞번호가 뒷번호의 접두어인지 확인
        for (int i = 0; i < phone_book.length - 1; i++) {
            // System.err.println("확인용::" + phone_book[i + 1]);
            if (phone_book[i + 1].startsWith(phone_book[i])) {
                return false;
            }
        }

        // 3.여기까지 오면 접두어가 없는 것.
        boolean answer = true;
        return answer;
    }

    public static void main(String[] args) {
        String[] phone_book = { "119", "97674223", "1195524421" };
        solution1 sol = new solution1();
        System.out.println("sol = " + sol.solution(phone_book));

    }
}
