class Solution {
    public Deque<Character> operation(String str){
        Deque<Character> dq=new ArrayDeque<>();
        char[] ch=str.toCharArray();
        String s="";
        for(Character c:ch){
            if(c=='#'){
                if (!dq.isEmpty()) {
                    dq.pop();
                }
            }else{
                dq.push(c);
            }
        }
        return dq;
    }
    public boolean backspaceCompare(String s, String t) {
        Deque<Character> a = operation(s);
        Deque<Character> b = operation(t);
        return Arrays.equals(a.toArray(), b.toArray());
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna