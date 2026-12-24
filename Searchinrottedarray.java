class Searchinrottedarray {

    public static int search(int arr[], int tar, int si, int ei) {
        if (si > ei) {
            return -1;
        }

        // kaam
        int mid = si + (ei - si) / 2; // (ei+si)/2

        if (tar == arr[mid]) {
            return mid;
        }

        // mid on line 1
        if (arr[si] <= arr[mid]) {
            // case a
            if (arr[si] <= tar && tar <= arr[ei]) { // left
                return search(arr, tar, si, mid - 1);
            }
            // case b
            else {
                return search(arr, tar, mid + 1, ei); // right
            }
        }

        // mid on line 2

        else {

            // case c
            if (arr[mid] <= tar && tar <= arr[ei]) { // right
                return search(arr, tar, mid + 1, ei);
            }

            // case d
            else {
                return search(arr, tar, si, mid - 1);
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = { 3, 5, 6, 8, 4, 1 };
        int target = 6;
        int targetIndx = search(arr, target, 0, arr.length - 1);
        System.out.println(targetIndx);
    }
}