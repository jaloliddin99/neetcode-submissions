class Solution {
   public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) {
            return new ArrayList<>();
        }

        Map<Character, String> phoneMap = new HashMap<>();
        phoneMap.put('2', "abc");
        phoneMap.put('3', "def");
        phoneMap.put('4', "ghi");
        phoneMap.put('5', "jkl");
        phoneMap.put('6', "mno");
        phoneMap.put('7', "pqrs");
        phoneMap.put('8', "tuv");
        phoneMap.put('9', "wxyz");

        List<String> results = new ArrayList<>();
        backtrack(results, phoneMap, digits, 0, new StringBuilder());
        return results;
    }

    private void backtrack(List<String> results, Map<Character, String> phoneMap, String digits, int index, StringBuilder current) {
        if (index == digits.length()) {
            results.add(current.toString());
            return;
        }

        String possibleLetters = phoneMap.get(digits.charAt(index));
        for (char letter : possibleLetters.toCharArray()) {
            current.append(letter);
            backtrack(results, phoneMap, digits, index + 1, current);
            current.deleteCharAt(current.length() - 1); // backtracking
        }
    }
}