class MergeSort {
    void mergeSort(int arr[], int start, int end) {
        if (start < end) {
            int mid = (start + end) / 2;
            mergeSort(arr, start, mid);
            mergeSort(arr, mid + 1, end);
            merge(arr, start, mid, end);
        }
    }

    void merge(int arr[], int start, int mid, int end) {
        int i = start;
        int j = mid + 1;
        int k = start;
        int[] ar = new int[5];

        while (i <= mid && j <= end) {
            if (arr[i] < arr[j]) {
                ar[k] = arr[i];
                i++;
            } else {
                ar[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            ar[k] = arr[i];
            i++;
            k++;
        }

        while (j <= end) {
            ar[k] = arr[j];
            j++;
            k++;
        }

        for (i = start; i <= end; i++) {
            arr[i] = ar[i];
        }

       
    }

    public static void main(String[] args) {
        int[] arr = {5, 7, 3, 9, 1};
        int start = 0;
        int end = arr.length - 1;
        MergeSort m = new MergeSort();
        m.mergeSort(arr, start, end);
        for (int v = 0; v < arr.length; v++) {
            System.out.print(arr[v] + " ");
        }
    }
}

	
