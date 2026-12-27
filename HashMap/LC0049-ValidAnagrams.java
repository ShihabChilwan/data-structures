class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();

        for (String word : strs) {
            char[] letters = word.toCharArray();      // "tea" -> ['t','e','a']
            Arrays.sort(letters);                     // -> ['a','e','t']
            String key = new String(letters);         // -> "aet"

            if (!groups.containsKey(key)) {
                groups.put(key, new ArrayList<>());   // first time: empty list
            }
            groups.get(key).add(word);                // add the original word
        }

        return new ArrayList<>(groups.values());
    }
}
