class Solution {
    public boolean isValid(String s) {
        Stack<Character> bracket = new Stack<>();
        for(int i=0; i<s.length(); i++){
           char ch = s.charAt(i);
           if(ch == '(' || ch =='{' || ch =='['){
            bracket.push(ch);
           }else{
            if(bracket.isEmpty()){
                return false;
            }
            char top = bracket.pop();
            if (ch == ')' && top != '(' ||
                    ch == '}' && top != '{' ||
                    ch == ']' && top != '[') {
                    return false;
                }
           }
            
        }
        return bracket.isEmpty();
    }
}