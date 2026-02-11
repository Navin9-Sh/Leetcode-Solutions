class Solution {
    public int missingNumber(int[] arr) {
        int n = arr.length;
        int sum = 0;
        int total = n*(n+1)/2;
        for(int i=0;i<n;i++){
            sum = sum+arr[i];
        }
        return total - sum;
    }
}