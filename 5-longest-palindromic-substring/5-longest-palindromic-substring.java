class Solution {
    public String longestPalindrome(String s) {
        int st = 0;
        int en = 0;
        int max=1;
         // we will use diffent approach for odd and even numbers for od one will be centre gose left rigth left right diff for other
        for(int i=0;i<s.length();i++){
           int l=i;
           int r=i; // for odd in case of even it will be different
            while(l>=0 && r<s.length()){
                if(s.charAt(l)==s.charAt(r)){
                    l--;
                    r++;// we dont need to keep count as we can do it with st and end indexes help
                }else{
                    break;
                }
            }
        
       int len = r-l-1;//0 based indexing ha guys
        if(len>max){
            max = len;
            st=l+1;
            en = r-1;
        }
        }
        
        // even case
         for(int i=0;i<s.length();i++){
           int l=i;
           int r=i+1; // for odd in case of even it will be different
            while(l>=0 && r<s.length()){
                if(s.charAt(l)==s.charAt(r)){
                    l--;
                    r++;// we dont need to keep count as we can do it with st and end indexes help
                }else{
                    break;
                }
            }
        
       int len = r-l-1;//0 based indexing ha guys
        if(len>max){
            max = len;
            st=l+1;
            en = r-1;
        }
        }
        return s.substring(st,en+1);
    }
}