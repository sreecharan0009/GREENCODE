class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(String s:tokens){
            if(s.matches("-?\\d+")){
                st.push(Integer.parseInt(s));
            }
            else{
                if(s.matches("\\+")){
                    int a=st.pop();
                    int b=st.pop();
                    int op=a+b;
                    st.push(op);
                }
                else if(s.matches("-")){
                    int a=st.pop();
                    int b=st.pop();
                    int op=b-a;
                    st.push(op);
                }
                else if(s.matches("\\*")){
                    int a=st.pop();
                    int b=st.pop();
                    int op=a*b;
                    st.push(op);
                }
                else if(s.matches("/")){
                    int a=st.pop();
                    int b=st.pop();
                    int op=b/a;
                    st.push(op);
                }
            }
        }
        return st.pop();
    }
}