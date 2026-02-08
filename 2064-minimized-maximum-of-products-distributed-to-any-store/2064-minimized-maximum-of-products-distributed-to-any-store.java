class Solution {
    public boolean isPossible(int max_qntity, int n, int[] arr){
        int stores = 0;
        for(int i=0;i<arr.length;i++){ //O(n)
            if(arr[i]%max_qntity == 0) stores += arr[i]/max_qntity;  //bcoz we wanted to see that only one type of product should be distributed in particular stores //even
            else stores += arr[i]/max_qntity + 1; //odd 
        }
        if(stores>n) return false;
        return true;
    }
    public int minimizedMaximum(int n, int[] arr) {
        int m = arr.length;
        int mx = Integer.MIN_VALUE;
        for(int i=0;i<m;i++){
            mx = Math.max(mx,arr[i]);
        }
        int lo = 1,hi = mx;
        int maxAns=0;//initially 0 products are distrubuted
        while(lo<=hi){  //O(log(mx))
            int mid = lo +(hi-lo)/2;
            if(isPossible(mid,n,arr)){  //it means for particular size of stores(n), all the products(arr) have been distributed with the particular minimized maximum quantity(mid)
                maxAns = mid;
                hi = mid-1;
            }
            else lo = mid+1;
        }
        return maxAns;
    }
}