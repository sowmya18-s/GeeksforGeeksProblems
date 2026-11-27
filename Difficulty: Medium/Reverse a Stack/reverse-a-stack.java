class Solution {
    public void insertAtBottom(Stack<Integer> st,int ele){
        if(st.isEmpty()){
            st.push(ele);
            return;
        }
        int temp=st.pop();
        insertAtBottom(st,ele);
        st.push(temp);
    }
    public void reverse(Stack<Integer> st){
        if(st.isEmpty()){
            return;
        }
        int popped=st.peek();
        st.pop();
        reverse(st);
        insertAtBottom(st,popped);
    }
    public void reverseStack(Stack<Integer> st) {
        // Your code goes here
        reverse(st);

    }
}