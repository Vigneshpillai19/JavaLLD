package MergeSortThreading;

public class Sort implements Runnable {
    int startIndex;
    int endIndex;
    int[] arr;

    public Sort(int si, int ei, int[] arr) {
        this.startIndex = si;
        this.endIndex = ei;
        this.arr = arr;
    }

    @Override
    public void run() {
        if (this.startIndex >= this.endIndex) {
            return;
        }

        int mid = (this.startIndex + this.endIndex) / 2;
        Sort arr_1 = new Sort(this.startIndex, mid, this.arr);
        Sort arr_2 = new Sort(mid + 1, this.endIndex, this.arr);

        Thread t1 = new Thread(arr_1);
        Thread t2 = new Thread(arr_2);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();

            this.merge();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void merge() throws Exception {
        int[] aux_arr = new int[this.endIndex - this.startIndex + 1];
        int index = 0;
        int mid = (this.startIndex + this.endIndex) / 2;

        int s1 = this.startIndex, e1 = mid, s2 = mid + 1, e2 = this.endIndex;
        while (s1 <= e1 && s2 <= e2) {
            if (this.arr[s1] <= this.arr[s2]) {
                aux_arr[index++] = this.arr[s1++];
            } else {
                aux_arr[index++] = this.arr[s2++];

            }
        }

        while (s1 <= e1) {
            aux_arr[index++] = this.arr[s1++];
        }

        while (s2 <= e2) {
            aux_arr[index++] = this.arr[s2++];
        }

        index = 0;
        for (int i = this.startIndex; i <= this.endIndex; i++) {
            this.arr[i] = aux_arr[index++];
        }
    }
}
