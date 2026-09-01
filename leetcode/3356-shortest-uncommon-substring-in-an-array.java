// 3356. Shortest Uncommon Substring in an Array
// https://leetcode.com/problems/shortest-uncommon-substring-in-an-array/
// Difficulty: Medium

class Solution {
    public String[] shortestSubstrings(String[] arr) {
        int n = arr.length;
        String[] answer = new String[n];

        // Constants for rolling hash
        final long BASE = 26;
        final long MOD = 1_000_000_007;

        for (int i = 0; i < n; i++) {
            String currentString = arr[i];
            int stringLength = currentString.length();

            // Binary search to find shortest unique substring
            int left = 1;
            int right = stringLength;
            String shortestUnique = "";

            while (left <= right) {
                int mid = (left + right) / 2;

                // Compute hashes for all substrings of length 'mid' in all strings
                HashSet<Long>[] allHashes = new HashSet[n];
                for (int j = 0; j < n; j++) {
                    allHashes[j] = new HashSet<>();
                    String s = arr[j];
                    int sLen = s.length();

                    if (sLen >= mid) {
                        // Compute hash for first substring
                        long hash = 0;
                        long highestPower = 1;

                        // Calculate highest power for later use
                        for (int k = 0; k < mid - 1; k++) {
                            highestPower = (highestPower * BASE) % MOD;
                        }

                        // Compute initial hash
                        for (int k = 0; k < mid; k++) {
                            hash = (hash * BASE + (s.charAt(k) - 'a' + 1)) % MOD;
                        }
                        allHashes[j].add(hash);

                        // Rolling hash for remaining substrings
                        for (int k = mid; k < sLen; k++) {
                            // Remove first character
                            hash = (hash - ((s.charAt(k - mid) - 'a' + 1) * highestPower) % MOD + MOD) % MOD;
                            // Add new character
                            hash = (hash * BASE + (s.charAt(k) - 'a' + 1)) % MOD;
                            allHashes[j].add(hash);
                        }
                    }
                }

                // Find unique substrings for current string
                ArrayList<String> candidates = new ArrayList<>();

                for (int start = 0; start <= stringLength - mid; start++) {
                    String substring = currentString.substring(start, start + mid);
                    long subHash = 0;

                    // Compute hash for this substring
                    for (int k = 0; k < mid; k++) {
                        subHash = (subHash * BASE + (substring.charAt(k) - 'a' + 1)) % MOD;
                    }

                    // Check if this substring is unique
                    boolean isUnique = true;
                    for (int j = 0; j < n; j++) {
                        if (i != j && allHashes[j].contains(subHash)) {
                            // Verify to handle hash collisions
                            if (isSubstring(arr[j], substring)) {
                                isUnique = false;
                                break;
                            }
                        }
                    }

                    if (isUnique) {
                        candidates.add(substring);
                    }
                }

                if (!candidates.isEmpty()) {
                    // Found unique substrings of this length
                    // Sort to find lexicographically smallest
                    Collections.sort(candidates);
                    shortestUnique = candidates.get(0);
                    right = mid - 1; // Try for shorter length
                } else {
                    left = mid + 1; // Try for longer length
                }
            }

            answer[i] = shortestUnique;
        }

        return answer;
    }

    private boolean isSubstring(String s, String sub) {
        return s.contains(sub);
    }
}
