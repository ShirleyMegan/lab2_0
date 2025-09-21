public class Driver {
    public static void main(String[] args) {
        int[] arr = ArrayUtils.fillArray();
        ArrayUtils.printList(arr);
//test commit

        int pos = ArrayUtils.linearSearch(arr);
        System.out.println("linearSearch returned: " + pos);

        System.out.print("Enter k for smallestkth: ");
        int k = ArrayUtils.sc.nextInt();
        int kth = ArrayUtils.smallestkth(arr, k);
        System.out.println("smallestkth returned: " + kth);

        int[][] lists = ArrayUtils.generateLists();
        ArrayUtils.benchmarkLists(lists);
    }
}
