class Solution {
    public int secondHighest(String s) {
        boolean seen = false;
        for(char a : "9876543210".toCharArray()){
            if(s.indexOf(a) >= 0){
                if(seen) {
                    return a - '0';
                }
                seen = true;
            }
        }
        return -1;
    }
}
