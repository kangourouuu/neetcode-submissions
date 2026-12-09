class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> group = new HashMap<>();
        List<String> res = new ArrayList<>();

        for (String s : strs) {
            char[] charStr = s.toCharArray();
            Arrays.sort(charStr);
            String key = new String(charStr);
            group.computeIfAbsent(key, v -> new ArrayList<>()).add(s);
        }

        return new ArrayList(group.values());
    }
}
