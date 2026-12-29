class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();
        int sum=0;
        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("C")){
                st.pop();
            }
            else if(operations[i].equals("D")){
                int a =st.peek();
                st.push(a*2);
            }
            else if(operations[i].equals("+")){
                int b=st.pop();
                int c=st.pop();
                st.push(c);
                st.push(b);
                st.push(b+c);
            }
            else st.push(Integer.parseInt(operations[i]));
        }
        while(!st.isEmpty()){
            sum+=st.pop();
        }
        return sum;
    }
}