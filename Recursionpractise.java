class Recursionpractise {

    public static void findOccurence(int arr[], int key, int index) {
        if (index == arr.length) {
            return;
        }
        if (arr[index] == key) {
            System.out.print(index + " ");
        }

        findOccurence(arr, key, index + 1);
    }

    public static void digitprint(int n) {
        String word[] = { "zero", "one", "two", "three", "three", "four", "five", "six", "seven", "eight", "nine" };

        if (n == 0) {
            return;
        }

        digitprint(n / 10);

        int lastdigit = n % 10;

        System.out.print(word[lastdigit] + " ");
    }

    public static int lengthOfString(String str, int index) {
        int count = 0;

        if (index == str.length()) {
            return 0;
        }

        return 1 + lengthOfString(str, index + 1);
    }

    public static int subString(String str, int start, int end) {
        if (start == str.length()) {
            return 0;
        }
        if (end == str.length()) {
            return subString(str, start + 1, start + 1);
        }

        int count = 0;

        if (str.charAt(start) == str.charAt(end)) {
            count = 1;
        }

        return count + subString(str, start, end + 1);
    }

    public static void towerOfHanoi(int n, String src, String helper, String des) {

        if (n == 1) {
            System.out.println(" transfer disk " + n + " from " + src + " to " + des);
            return;
        }

        towerOfHanoi(n - 1, src, des, helper);

        System.out.println(" tranfer disk " + n + " from " + src + " to " + helper);

        towerOfHanoi(n - 1, helper, src, des);

    }

    public static void main(String[] args) {
        int arr[] = { 3, 4, 5, 7, 2, 3, 4, 2 };
        int key = 2;

        findOccurence(arr, key, 0);

        System.out.println();

        digitprint(2013);

        System.out.println();

        System.out.println(lengthOfString("divyanshi", 0));

        System.out.print(subString("abcab", 0, 0));

        System.out.println();

        towerOfHanoi(3, "A", "B", "C");
    }
}