class Solution {
    public long countPairs(String[] words) {
        Map<String, Long> map = new HashMap<>();
        for(String w : words){
            StringBuilder sb = new StringBuilder();
            for(int i = 1; i < w.length(); i++){
                sb.append((char) ((w.charAt(i) - w.charAt(0) + 26)%26));
            }
            String key = sb.toString();
            map.merge(key, 1L, Long::sum);
        }
        long count = 0;
        for (long freq : map.values()){
            count += freq*(freq-1)/2;
        }
        return count;
    }
}
