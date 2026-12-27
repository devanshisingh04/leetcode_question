class Solution {
    public String decodeString(String s) {
        int num = 0;
        String str = "";
        Stack<Integer> count = new Stack<>();
        Stack<String>  val= new Stack<>();

        for(int i =0; i<s.length();i++){
            char ch = s.charAt(i);    
        if(Character.isDigit(ch)){
            num = num*10+(ch-'0'); 
        }
        else if(ch =='['){
            count.push(num);
            val.push(str);
            num = 0; 
            str = "";
        }
        else if(ch == ']'){
           int repeat = count.pop();
            String previous = val.pop();
            str = previous + str.repeat(repeat);
        }
        else{
            str = str+ch;
        }
    }
        return str;
        
    }
}