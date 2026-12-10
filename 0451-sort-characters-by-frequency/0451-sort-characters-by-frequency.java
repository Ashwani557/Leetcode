class Solution {
    public String frequencySort(String s) {

        // Step 1: Create HashMap
        HashMap<Character, Integer> res = new HashMap<>();

        // Step 2: Count frequency
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            res.put(ch, res.getOrDefault(ch, 0) + 1);
        }

        // Step 3: Extract unique characters
        List<Character> list = new ArrayList<>(res.keySet());

        // Step 4: Sort by decreasing frequency
        list.sort((a, b) -> res.get(b) - res.get(a));

        // Step 5: Build final string
        StringBuilder ans = new StringBuilder();

        for (char ch : list) {
            for (int i = 0; i < res.get(ch); i++) {
                ans.append(ch);
            }
        }

        return ans.toString();
    }
}