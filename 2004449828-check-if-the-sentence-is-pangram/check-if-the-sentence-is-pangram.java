class Solution {
    public boolean checkIfPangram(String s) {
        int n = s.length();
        int [] arr = new int[26];
        for (int i =0 ;i<n;i++){
            arr[s.charAt(i)-'a']++;
        }
        for (int i = 0;i<arr.length;i++){
            if(arr[i]==0) return false;
        }
        return true;
    }
}
