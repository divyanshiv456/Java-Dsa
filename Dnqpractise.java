class Dnqpractise {

    public static void printarr(String arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void mergesort(String arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }

        int mid = si + (ei - si) / 2;
        mergesort(arr, si, mid);
        mergesort(arr, mid + 1, ei);
        merge(arr, si, mid, ei);
    }

    public static void merge(String arr[], int si, int mid, int ei) {
        String temp[] = new String[ei - si + 1];
        int i = si;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= ei) {
            if (arr[i].compareTo(arr[j]) <= 0) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        for (i = 0; i < temp.length; i++) {
            arr[si + i] = temp[i];
        }
    }

    public static int majorElement(int arr[], int si, int ei) {
        if (si == ei) {
            return arr[si];
        }

        int mid = si + (ei - si) / 2;
        int left = majorElement(arr, si, mid);
        int right = majorElement(arr, mid + 1, ei);

        if (left == right) {
            return left;
        }

        // left or right occurence
        int leftcount = count(arr, left, si, ei);
        int rightcount = count(arr, right, si, ei);

        return leftcount > rightcount ? left : right;
    }

    public static int count(int arr[], int key, int si, int ei) {
        int count = 0;

        for (int i = si; i < arr.length; i++) {
            if (arr[i] == key) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String arr[] = { "sun", "earth", "mars", "mercury" };
        mergesort(arr, 0, arr.length - 1);
        printarr(arr);

        int nums[] = { 3, 6, 6, 6, 6, 6, 5, 3, 7, 3 };
        int majorElement = majorElement(nums, 0, arr.length - 1);
        System.out.print(majorElement);

    }
}