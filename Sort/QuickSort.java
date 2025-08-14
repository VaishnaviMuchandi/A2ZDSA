class QuickSort {
    void quickSort(int arr[], int start, int end) {
        if (start < end) {
            int loc = partition(arr, start, end);
            quickSort(arr, start, loc - 1);
            quickSort(arr, loc + 1, end);
        }
    }

    int partition(int arr[], int start, int end) {
        int pivot = arr[start];
        int i = start + 1;
        int j = end;

        
            while (i <= j && arr[i] <= pivot) {
                i++;
            }
            while (i <= j && arr[j] > pivot) {
                j--;
            }
            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        

        arr[start] = arr[j];
        arr[j] = pivot;
        return j;
    }

    public static void main(String[] args) {
        int[] arr = {5, 7, 3, 9, 1};
        int start = 0;
        int end = arr.length - 1;
        QuickSort q = new QuickSort();
        q.quickSort(arr, start, end);

        for (int v = 0; v < arr.length; v++) {
            System.out.print(arr[v] + " ");
        }
    }
}
