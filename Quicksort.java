class Quicksort {

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void quicksort(int arr[], int st, int en) {
        if (st >= en) {
            return;
        }

        int pidx = partition(arr, st, en);
        quicksort(arr, st, pidx - 1); // left part
        quicksort(arr, pidx + 1, en); // right part

    }

    public static int partition(int arr[], int st, int en) {
        // last element as pivot
        int pivot = arr[en];
        int i = -1;

        for (int j = st; j < en; j++) {
            if (arr[j] <= pivot) {
                i++;

                // swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }

        }
        i++;

        // swap
        int temp = pivot;
        arr[en] = arr[i];
        arr[i] = temp;
        return i;
    }

    public static void main(String args[]) {
        int arr[] = { 3, 7, 2, 5, 1, 6 };

        quicksort(arr, 0, arr.length - 1);
        printArr(arr);

    }
}