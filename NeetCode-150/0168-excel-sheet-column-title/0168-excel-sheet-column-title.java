class Solution {
    public String convertToTitle(int columnNumber) {
        int div = columnNumber/26;
        int rem = columnNumber % 26;
        StringBuilder sb = new StringBuilder();
        

        while ( columnNumber>0)
        {   columnNumber --;
            char s = (char)('A' + (columnNumber%26));
            sb.append(s);
            columnNumber /= 26;



        }
        return sb.reverse().toString();
        
    }
}