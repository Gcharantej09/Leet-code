
class Solution {
    public String reverseByType(String s) {

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            // Left la letter nasel tar pudhe ja
            if (!Character.isLetter(arr[left])) {
                left++;
            }

            // Right la letter nasel tar mage ye
            else if (!Character.isLetter(arr[right])) {
                right--;
            }

            // Donhi letters astil tar swap kar
            else {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        // Special characters reverse karanyasathi
        left = 0;
        right = arr.length - 1;

        while (left < right) {

            // Left la special character nasel tar pudhe ja
            if (Character.isLetter(arr[left])) {
                left++;
            }

            // Right la special character nasel tar mage ye
            else if (Character.isLetter(arr[right])) {
                right--;
            }

            // Donhi special characters astil tar swap kar
            else {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        return new String(arr);
    }
}