class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> dq = new ArrayDeque<>();

        for (String op : operations) {
            if (op.equals("+")) {
                int first = dq.removeLast();
                int second = dq.peekLast();

                int score = first + second;

                dq.addLast(first);   // restore
                dq.addLast(score);
            }
            else if (op.equals("D")) {
                dq.addLast(dq.peekLast() * 2);
            }
            else if (op.equals("C")) {
                dq.removeLast();
            }
            else {
                dq.addLast(Integer.parseInt(op));
            }
        }

        int sum = 0;
        for (int score : dq) {
            sum += score;
        }

        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna