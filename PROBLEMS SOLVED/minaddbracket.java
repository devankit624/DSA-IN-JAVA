class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0;
        int addition = 0;
        for(char ch : s.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '['){
                open++;
            }
            else{
                if(open > 0){
                    open--;
                }
                else{
                    addition++;
                }
            }
        }

        int finalans = open + addition;

        return finalans;
    }
}
