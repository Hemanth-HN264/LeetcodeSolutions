class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Deque<Integer> st=new ArrayDeque<>();
        int[] res=new int[temp.length];

        for(int i=temp.length-1;i>=0;i--){
            while(!st.isEmpty() && temp[st.peek()]<=temp[i]){
                st.pop();
            }
            if(st.isEmpty()){
                res[i]=0;
            }
            if(!st.isEmpty()){
                res[i]=st.peek()-i;
            }
            st.push(i);
        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna