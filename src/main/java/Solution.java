class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        Set<Character> set = new HashSet<>();
        for(char ch : brokenLetters.toCharArray()) {
            set.add(ch);
        }
        int res = 0;
        String[] arr = text.split(" ");
        for(int i = 0; i < arr.length; i++) {
            boolean flag = true;
            for(int j = 0; j < arr[i].length(); j++) {
                if(set.contains(arr[i].charAt(j))) {
                    flag = false;
                    break;
                }
            }
            if(flag) {
                res++;
            }
        }


        return res;
    }
}