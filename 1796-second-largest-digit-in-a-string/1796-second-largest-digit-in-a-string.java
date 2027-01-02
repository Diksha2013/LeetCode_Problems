class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> ts = new TreeSet<>();
        for(int i = 0; i<s.length(); i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                ts.add(s.charAt(i)-'0');
            }
        }

        if (ts.size() < 2) {
            return -1;
        }
        
        ts.pollLast();          
        return ts.pollLast();
    }
}