class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> sString = new HashMap<>();
        Map<Character, Integer> tString = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (sString.containsKey(c)) {
                sString.put(c, sString.get(c) + 1);
            } else {
                sString.put(c, 1);
            }
        }

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (tString.containsKey(c)) {
                tString.put(c, tString.get(c) + 1);
            } else {
                tString.put(c, 1);
            }
        }

        return sString.equals(tString);
    }
}
