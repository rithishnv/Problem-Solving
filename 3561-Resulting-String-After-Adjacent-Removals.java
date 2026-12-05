class Solution {
    public String resultingString(String s) {
        Stack<Character> stack=new Stack<>();
        for(char i:s.toCharArray()){
            if(stack.empty()){
                stack.push(i);
            }
            else if(Math.abs(stack.peek()-i)==1 || Math.abs(stack.peek()-i)==25){
                stack.pop();
            }
            else{
                stack.push(i);
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
}