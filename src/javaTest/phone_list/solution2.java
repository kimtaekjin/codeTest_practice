package src.javaTest.phone_list;

import java.util.Arrays;
import java.util.HashMap;

//Hash를 사용한 해결법
class solution2 {
    public boolean solution(String[] phone_book) {
        // 1. hashMap을 만든다.
        HashMap<String, Integer> map = new HashMap<>();
        for (int i = 0; i < phone_book.length; i++) {
            map.put(phone_book[i], 1);
        }
        System.out.println(map);
        // 2. 모든 전화번호의 접두어가 HashMap에 있는지 확인한다.
        for (int i = 0; i < phone_book.length; i++) {
            for (int j = 0; j < phone_book[i].length(); j++) {
                if (map.containsKey(phone_book[i].substring(0, j))) {
                    return false;
                }
            }
        }
        // 3.여기까지 오면 접두어가 없는 것.
        boolean answer = true;
        return answer;
    }

    public static void main(String[] args) {
        String[] phone_book = { "119", "97674223", "1195524421" };
        solution2 sol = new solution2();
        System.out.println("sol = " + sol.solution(phone_book));

    }
}
