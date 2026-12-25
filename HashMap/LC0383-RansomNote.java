class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character, Integer> tString = new HashMap<>();

        for (int i = 0; i < magazine.length(); i++) {
            char c = magazine.charAt(i);
            if (tString.containsKey(c)) {
                tString.put(c, tString.get(c) + 1);
            } else {
                tString.put(c, 1);
            }
        }

        for (int i = 0; i < ransomNote.length(); i++) {
            char c = ransomNote.charAt(i);
            if (tString.containsKey(c)) {
                if (tString.get(c) == 0) {
                    return false;
                } else {
                    tString.put(c, tString.get(c) - 1);
                }
            } else {
                return false;
            }
        }

        return true;
    }
}
