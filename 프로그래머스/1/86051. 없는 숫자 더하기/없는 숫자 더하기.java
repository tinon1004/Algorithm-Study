class Solution {
    public int solution(int[] numbers) {
        int answer = 0;
        
        for (int i = 1; i <= 9; i++) {
            int count = 0;
            
            for (int j = 0; j <= numbers.length -1; j++) {
                if (numbers[j] == i) {
                    count++;
                }
            }
            
            if (count == 0) {
                answer += i;
            }
        }
        
        return answer;
    }
}