class Solution {
    public int secondHighest(String s) {
        int firstMax = -1;
        int secondMax = -1;
        
        for (char ch : s.toCharArray()) {
            if (ch >= '0' && ch <= '9') {
                int num = ch - '0';
                
                if (num > firstMax) {
                    secondMax = firstMax;
                    firstMax = num;
                } else if (num < firstMax && num > secondMax) {
                    secondMax = num;
                }
            }
        }
        
        return secondMax;
    }
}
