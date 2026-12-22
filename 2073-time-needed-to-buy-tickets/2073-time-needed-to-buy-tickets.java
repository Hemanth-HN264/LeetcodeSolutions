class Solution {
    public int timeRequiredToBuy(int[] t, int k) {
        Deque<Integer> q=new ArrayDeque<>();
        for(int i=0;i<t.length;i++){
            q.offer(i);
        }
        int count=0;
        while(!q.isEmpty()){
            int first = q.poll();
            t[first] -= 1;
            count++;
            if(t[first] != 0){
                q.offer(first);
            }
            if(first == k && t[first] == 0){
                break;
            }
            
        }
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna