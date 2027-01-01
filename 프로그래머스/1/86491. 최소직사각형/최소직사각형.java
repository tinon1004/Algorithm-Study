class Solution {
    public int solution(int[][] sizes) {
        int answer = 0;
        
        int maxw = 0;
        int maxh = 0;
        int w = 0;
        int h = 0;
        
        for (int i = 0; i < sizes.length; i++) {
            
            w = Math.max(sizes[i][0], sizes[i][1]);
            h = Math.min(sizes[i][0], sizes[i][1]);
            
            maxw = Math.max(maxw, w);
            maxh = Math.max(maxh, h);
        }
        
        answer = maxw * maxh;
        
        return answer;
    }
}