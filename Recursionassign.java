class Recursionassign {
    // question 1
    public static void occurenceOfn(int arr[], int i, int key) {
        if (i == arr.length) {
            return;
        }
        if (arr[i] == key) {
            System.out.println(i);
        }
        occurenceOfn(arr, i + 1, key);

    }

    // question 2
    public static void printString(int n) {
        if (n == 0) {
            return;
        }
        printString(n / 10);

        int lastdigit = n % 10;

        switch (lastdigit) {
            case 0:
                System.out.print(" zero");
                break;

            case 1:
                System.out.print(" one");
                break;

            case 2:
                System.out.print(" two");
                break;

            case 3:
                System.out.print(" three");
                break;

            case 4:
                System.out.print(" four");
                break;

            case 5:
                System.out.print(" five");
                break;

            case 6:
                System.out.print(" six");
                break;

            case 7:
                System.out.print(" seven");
                break;

            case 8:
                System.out.print(" eight");
                break;

            case 9:
                System.out.print(" nine");
                break;
        }
    }

    // question 3

    public static void lengthOfString(String str){
        if(str.length == 0){
            return;
        }
    }

    public static void main(String[] args) {

        int arr[] = { 2, 3, 4, 5, 6, 4, 4 };
        occurenceOfn(arr, 0, 4);

        printString(1976);
    }
}