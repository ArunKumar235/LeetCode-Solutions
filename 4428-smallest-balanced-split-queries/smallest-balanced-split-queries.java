// collect events → sort → find the middle → check whether the middle events are at different indices.
class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        int n = s.length();

        // [first occurrence][last occurrence] for a-z
        int[][] occurrence = new int[26][2];
        
        for(int i = 0; i < 26; i++){
            occurrence[i][0] = n;
            occurrence[i][1] = -1;
        }

        for(int i = 0; i < n; i++){
            int ch = s.charAt(i) - 'a';
            occurrence[ch][0] = Math.min(occurrence[ch][0], i);
            occurrence[ch][1] = i;
        }

        // range of queries [a-z][a-z]
        // 26, 25, 24,..., 1, 26*(26+1) / 2 = 351 possiblities
        int[][] dp = new int[26][26];
        
        for(int a = 0; a < 26; a++){
            for(int b = a; b < 26; b++){
                List<Integer> positions = new ArrayList<>();

                for(int ch = a; ch <= b; ch++){
                    if(occurrence[ch][0] != n){
                        positions.add(occurrence[ch][0]);
                        positions.add(occurrence[ch][1]);
                    }
                }

                if(positions.size() == 0) continue;
                
                // abcba - ac - 0 1 2 2 3 4
                Collections.sort(positions);
                
                int mid = positions.size() / 2;

                if(positions.get(mid-1) < positions.get(mid)){
                    dp[a][b] = positions.get(mid-1); // split idx
                }else{
                    dp[a][b] = -1;
                }
            }
        }
        
        int[] res = new int[queries.length];
        for(int i = 0; i < queries.length; i++){
            res[i] = dp[queries[i].charAt(0) - 'a'][queries[i].charAt(1) - 'a'];
        }
        
        return res;
    }
}

// a b c b a
// 0 1 2 3 4

// a - 0 - 4
// b - 1 - 3
// c - 2


// positions = [0, 1, 2, 3, 4, 5]
// mid = 3
// middle positions are:
// positions[2] = 2
// positions[3] = 3

// positions = [0, 1, 2, 2, 3, 4]
// mid = 3
// middle positions are:
// positions[2] = 2
// positions[3] = 2
// Both occurrences happen at index 2.
// We cannot split between them because a split must happen between characters, not between two events at the same index.
