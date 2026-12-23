class Solution {
    public boolean isAnagram(String s, String t) {
        char[] x=s.toCharArray();
        char[] y=t.toCharArray();
        Arrays.sort(x);
        Arrays.sort(y);
        if(Arrays.equals(x,y)){
            return true;
        }
        else{
            return false;
        }
    }
}