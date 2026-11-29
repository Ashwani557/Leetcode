class Solution {
    public String reverseByType(String s) {

        char[] chars = s.toCharArray();

        reverse(chars, true);
        reverse(chars, false);

        return new String(chars);
    }

    private void reverse(char[] chars, boolean letters) {
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {

            if (Character.isLetter(chars[left]) != letters) {
                left++;
            } else if (Character.isLetter(chars[right]) != letters) {
                right--;
            } else {
                char temp = chars[left];
                chars[left] = chars[right];
                chars[right] = temp;

                left++;
                right--;
            }
        }
    }
}