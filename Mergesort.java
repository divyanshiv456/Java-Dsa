class Mergesort {

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void mergesort(int arr[], int st, int en) {
        // base
        if (st >= en) {
            return;
        }
        // kaam
        int mid = st + (en - st) / 2; // (si + en)/2
        mergesort(arr, st, mid); // left
        mergesort(arr, mid + 1, en); // right
        merge(arr, st, mid, en);
    }

    public static void merge(int arr[], int st, int mid, int en) {
        int temp[] = new int[en - st + 1];
        int i = st; // iteration for left part
        int j = mid + 1; // iteration for right part
        int k = 0; // iteration for temp array

        while (i <= mid && j <= en) {
            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }

            k++;
        }

        // left part
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // right part
        while (j <= en) {
            temp[k++] = arr[j++];
        }

        for (k = 0, i = st; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }
    }

    public static void main(String args[]) {
        int arr[] = { 3, 4, 5, 2, 8, 7, 9 };

        mergesort(arr, 0, arr.length - 1);
        printArr(arr);
    }
}