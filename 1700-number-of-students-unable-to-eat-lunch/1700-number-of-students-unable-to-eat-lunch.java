class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
       Deque<Integer> q=new ArrayDeque<>();
       for(int s:students){
        q.offer(s);
       }
       int top=0;
       int count=0;
       while(!q.isEmpty()){
        int first=q.poll();
        if(first==sandwiches[top]){
            top++;
            count=0;
        }
        else{
            q.offer(first);
            count++;
        }
        if(count>q.size()){
            break;
        }
       }
       return q.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna