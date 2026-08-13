package DSA;
public class MergeSort {

    static void mergeSort(int[] a, int low, int high) {

        if (low<high) {

            int mid = (low+high) / 2;

            mergeSort(a , low , mid);
            mergeSort(a , mid+1 , high);

            merge(a , low , mid , high);
        }
    }

    static void merge(int[] a , int low , int mid , int high) {

        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high) {

            if (a[i] < a[j]) {
                temp[k] = a[i];
                i++;
            } else {
                temp[k] = a[j];
                j++;
            }

            k++;
        }

        while (i <= mid) {
            temp[k] = a[i];
            i++;
            k++;
        }

        while (j <= high) {
            temp[k] = a[j];
            j++;
            k++;
        }

        for (i = low, k = 0; i <= high; i++, k++) {
            a[i] = temp[k];
        }
    }

    public static void main(String[] args) {

        int[] a = {86,76,77,1,2,4,0,6,65,43};

        mergeSort(a, 0, a.length - 1);

        for (int x : a) {
            System.out.print(x + " ");
        }
    }
}