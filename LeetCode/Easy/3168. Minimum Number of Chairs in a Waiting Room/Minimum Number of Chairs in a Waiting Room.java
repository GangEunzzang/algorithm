    class Solution {
        public int minimumChairs(String s) {
            char[] array = s.toCharArray();
            int maxUse = 0;
            int inuse = 0;

            for (char c : array) {
                if (c == 'E')  {
                    if (maxUse - inuse == 0 ) {
                        maxUse++;
                    }
                    inuse++;
                } else {
                    inuse--;
                }
            }

            return maxUse;
        }
    }