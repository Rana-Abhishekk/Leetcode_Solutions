class Solution {
    public String countAndSay(int n) {
        String val = "1";
        
        //loop through all numbers less than n-1 bcz, last character in the string 
        // will always be one.
        
        for(int i=0;i<(n-1);i++){
            // get the character at 0th position and it's count will be
            // 1 initially
            
            char c = val.charAt(0);
            int count = 1;
            
            // create new string for storing countAndSay for each numbers
            StringBuilder s = new StringBuilder();
            
            // run a loop from index 1 till last char of val and count
            // the frequencies of each character & add it to new stringbuilder
            for(int j=1;j<val.length();j++){
                
                // check if its same character as last one. if not,
                // append both freq and char to stringbuilder & update char
                // to char at jth index and reinitialize count to 1 for next char
                
                if(c!=val.charAt(j)){
                    s.append(count);
                    s.append(c);
                    c = val.charAt(j);
                    count=1;
                }
                else count++;
                // if same char as c the just increment the count
                
            }
            
            // append the char and its freq to string builder & convert stringbuilder
            // to string and store it in val
            
            s.append(count);
            s.append(c);
            val = s.toString();
            
        }
        
        return val;
    }
}