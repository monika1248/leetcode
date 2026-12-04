
class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        List<String> ans = new ArrayList<>();
        backtrack(s, wordDict, 0, "", ans);
        return ans;
    }

    void backtrack(String s, List<String> dict, int start,
                   String path, List<String> ans) {

        if (start == s.length()) {
            ans.add(path.trim());
            return;
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);

            if (dict.contains(word)) {
                backtrack(s, dict, end, path + word + " ", ans);
            }
        }
    }
}
