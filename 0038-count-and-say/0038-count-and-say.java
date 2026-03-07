class Solution {
    public String countAndSay(int n) {
        if(n==1) return "1"; //base case
        String s = countAndSay(n-1) + "@"; //to also get that last remaining that was not able modify due to loop break thats why if any one character is added at the last it will allow us to take that last string also
        //now we have to modify s
        String ans = "";
        int i=0,j=0;
        while(j<s.length()){
            if(s.charAt(i)==s.charAt(j)) j++;
            else{
                int len = j-i;
                ans += len;
                ans += s.charAt(i);
                i=j;
            }
        }
        return ans;
    }
}