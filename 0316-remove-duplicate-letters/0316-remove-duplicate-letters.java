class Solution {
    public String removeDuplicateLetters(String s) {
        int[] li=new int[26];
        boolean[] seen=new boolean[26];
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            li[s.charAt(i)-'a']=i;
        }
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int idx=ch-'a';
            if(seen[idx]) continue;
            while(!st.isEmpty() && st.peek()>ch && li[st.peek()-'a']>i){
                char top=st.pop();
                seen[top-'a']=false;
            }
            st.push(ch);
            seen[ch-'a']=true;
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}