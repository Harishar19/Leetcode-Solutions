class Solution {
    public int firstMatchingIndex(String s) {
        for(int i = 0; i<s.length();i++){
            char[] arr = s.toCharArray();
            int n = arr.length;
            if(arr[i] == arr[n - i - 1]){
                return i;
            }
        }
        return -1;
    }
}