class Solution {
    static ArrayList<String> res;
    public static void printParanthesis(int open,int close,int n,String s){
        if(s.length()==2*n){
            res.add(s);
            return;
        }
        if(open<n) printParanthesis(open+1,close,n,s+"(");
        if(close<open) printParanthesis(open,close+1,n,s+")");
    }
    public List<String> generateParenthesis(int n) {
        res = new ArrayList<>();
        printParanthesis(0,0,n,"");
        return res;
    }
}