class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length())
        {
            return "";
        }
        int left = 0;
        int start = 0;
        int minLength = Integer.MAX_VALUE;

        int[] need = new int[128];
        int[] window = new int[128];

        int formed = 0;
        int requredCount = 0;

        for (char ch : t.toCharArray()) {
            if (need[ch] == 0) {
                requredCount++;
            }
            need[ch]++;
        }

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window[c]++;

            if (need[c] > 0 && window[c] == need[c]) {
                formed++;
            }

            while (formed == requredCount) {
                int currentLength = right - left + 1;

                if (currentLength < minLength) {
                    minLength = currentLength;
                    start = left;
                }

                char leftChar = s.charAt(left);
                window[leftChar]--;

                if (need[leftChar] > 0 && window[leftChar] < need[leftChar]) {
                    formed--;

                }

                left++;

            }

            

        }
        if (minLength == Integer.MAX_VALUE) {
                return "";
            }

        return s.substring(start,start + minLength);

    }
}