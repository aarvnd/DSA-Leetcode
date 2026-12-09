class Solution {
    public int minOperations(String s) {
        int n = s.length();
       int answer = Integer.MAX_VALUE;
        for (int rot = 0; rot< n; rot++){
            int cost = rot;
            for(int i = 0; i < n / 2; i++){
                char left = s.charAt((rot + i) % n);
                char right = s.charAt((rot + n-1-i) % n);
                int diff1, diff2;
                diff1 = ((left - right+26) % 26 );
                diff2 = (( right - left + 26) % 26);

                cost += Math.min(diff1, diff2);
    }
            answer = Math.min(answer, cost);

}
            return answer;
}

}
