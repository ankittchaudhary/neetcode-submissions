class Solution {
    public boolean isValid(String s) {
        // initialize array behave like stack
        char[] charr = new char[s.length()]; 
        int top =-1; //so we can say array/stack is empty

        for(int i =0; i<s.length(); i++){
            //get character
            char ch = s.charAt(i);
            //if open bracket add to stack
            if(ch=='(' || ch=='[' || ch=='{'){
                top++;
                charr[top]=ch;
            } else{
                //first check if stack is already empty
                if(top==-1) return false;

                //if close bracket, match it if open one present in stack
                char topChar = charr[top]; //stack's 
                if((ch==')' && topChar=='(') || (ch==']' && topChar=='[') || (ch=='}' && topChar=='{') ){
                    top--; //remove pairs or valid ones
                } else{
                    return false;
                }
            }
        }

        return top==-1; //if top still is there means false, if empty means all valid and closed
    }
}
