/**
 * 冒泡排序类
 *
 * @author Claude
 * @since 1.0.0
 */
public class BubbleSort {

    /**
     * 对数组进行冒泡排序（升序）
     *
     * @param arr 待排序的数组
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }

        int n = arr.length;

        // 外层循环：控制排序的轮数
        for (int i = 0; i < n - 1; i++) {
            // 内层循环：比较相邻元素并交换
            for (int j = 0; j < n - 1 - i; j++) {
                // 如果前一个元素大于后一个元素，交换
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    /**
     * 优化版冒泡排序（增加标志判断，提前退出）
     *
     * @param arr 待排序的数组
     */
    public static void bubbleSortOptimized(int[] arr) {
        if (arr == null || arr.length == 0) {
            return;
        }

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // 如果这一轮没有发生交换，说明数组已排序
            if (!swapped) {
                break;
            }
        }
    }

    /**
     * 打印数组
     *
     * @param arr 要打印的数组
     */
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    /**
     * 主方法：演示冒泡排序
     */
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("原始数组：");
        printArray(arr);

        bubbleSort(arr);

        System.out.println("排序后的数组：");
        printArray(arr);

        // 演示优化版本
        int[] arr2 = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("\n使用优化版冒泡排序：");
        System.out.println("原始数组：");
        printArray(arr2);

        bubbleSortOptimized(arr2);

        System.out.println("排序后的数组：");
        printArray(arr2);
    }
}
