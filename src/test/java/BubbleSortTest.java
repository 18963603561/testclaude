import org.junit.jupiter.api.Test;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 冒泡排序的单元测试类
 *
 * @author Claude
 * @since 1.0.0
 */
class BubbleSortTest {

    /**
     * 测试基础冒泡排序：正常数组
     */
    @Test
    void testBubbleSortNormal() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        BubbleSort.bubbleSort(arr);

        assertArrayEquals(expected, arr, "数组应该按升序排序");
    }

    /**
     * 测试基础冒泡排序：单个元素
     */
    @Test
    void testBubbleSortSingleElement() {
        int[] arr = {42};
        int[] expected = {42};

        BubbleSort.bubbleSort(arr);

        assertArrayEquals(expected, arr, "单个元素数组应保持不变");
    }

    /**
     * 测试基础冒泡排序：两个元素
     */
    @Test
    void testBubbleSortTwoElements() {
        int[] arr = {2, 1};
        int[] expected = {1, 2};

        BubbleSort.bubbleSort(arr);

        assertArrayEquals(expected, arr, "两个元素应该正确排序");
    }

    /**
     * 测试基础冒泡排序：已排序数组
     */
    @Test
    void testBubbleSortAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        BubbleSort.bubbleSort(arr);

        assertArrayEquals(expected, arr, "已排序数组应保持不变");
    }

    /**
     * 测试基础冒泡排序：逆序数组
     */
    @Test
    void testBubbleSortReverse() {
        int[] arr = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};

        BubbleSort.bubbleSort(arr);

        assertArrayEquals(expected, arr, "逆序数组应正确排序");
    }

    /**
     * 测试基础冒泡排序：包含重复元素
     */
    @Test
    void testBubbleSortWithDuplicates() {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6};
        int[] expected = {1, 1, 2, 3, 4, 5, 6, 9};

        BubbleSort.bubbleSort(arr);

        assertArrayEquals(expected, arr, "包含重复元素的数组应正确排序");
    }

    /**
     * 测试基础冒泡排序：包含负数
     */
    @Test
    void testBubbleSortWithNegative() {
        int[] arr = {-1, 5, -3, 0, 2};
        int[] expected = {-3, -1, 0, 2, 5};

        BubbleSort.bubbleSort(arr);

        assertArrayEquals(expected, arr, "包含负数的数组应正确排序");
    }

    /**
     * 测试基础冒泡排序：空数组
     */
    @Test
    void testBubbleSortEmptyArray() {
        int[] arr = {};
        int[] expected = {};

        BubbleSort.bubbleSort(arr);

        assertArrayEquals(expected, arr, "空数组应保持为空");
    }

    /**
     * 测试基础冒泡排序：null 数组
     */
    @Test
    void testBubbleSortNullArray() {
        // 不应该抛出异常
        assertDoesNotThrow(() -> BubbleSort.bubbleSort(null), "null 数组不应抛出异常");
    }

    /**
     * 测试优化版冒泡排序：正常数组
     */
    @Test
    void testBubbleSortOptimizedNormal() {
        int[] arr = {64, 34, 25, 12, 22, 11, 90};
        int[] expected = {11, 12, 22, 25, 34, 64, 90};

        BubbleSort.bubbleSortOptimized(arr);

        assertArrayEquals(expected, arr, "优化版排序应正确排序数组");
    }

    /**
     * 测试优化版冒泡排序：已排序数组（测试提前退出）
     */
    @Test
    void testBubbleSortOptimizedAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        BubbleSort.bubbleSortOptimized(arr);

        assertArrayEquals(expected, arr, "优化版在已排序数组上应提前退出");
    }

    /**
     * 测试优化版冒泡排序：逆序数组
     */
    @Test
    void testBubbleSortOptimizedReverse() {
        int[] arr = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};

        BubbleSort.bubbleSortOptimized(arr);

        assertArrayEquals(expected, arr, "优化版应正确排序逆序数组");
    }

    /**
     * 测试优化版冒泡排序：单个元素
     */
    @Test
    void testBubbleSortOptimizedSingleElement() {
        int[] arr = {42};
        int[] expected = {42};

        BubbleSort.bubbleSortOptimized(arr);

        assertArrayEquals(expected, arr, "优化版单个元素数组应保持不变");
    }

    /**
     * 测试优化版冒泡排序：包含重复元素
     */
    @Test
    void testBubbleSortOptimizedWithDuplicates() {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6};
        int[] expected = {1, 1, 2, 3, 4, 5, 6, 9};

        BubbleSort.bubbleSortOptimized(arr);

        assertArrayEquals(expected, arr, "优化版应正确处理重复元素");
    }

    /**
     * 测试优化版冒泡排序：空数组
     */
    @Test
    void testBubbleSortOptimizedEmptyArray() {
        int[] arr = {};
        int[] expected = {};

        BubbleSort.bubbleSortOptimized(arr);

        assertArrayEquals(expected, arr, "优化版空数组应保持为空");
    }

    /**
     * 测试优化版冒泡排序：null 数组
     */
    @Test
    void testBubbleSortOptimizedNullArray() {
        assertDoesNotThrow(() -> BubbleSort.bubbleSortOptimized(null), "优化版 null 数组不应抛出异常");
    }

    /**
     * 测试两个排序方法的结果一致性
     */
    @Test
    void testBothMethodsProduceSameResult() {
        int[] arr1 = {64, 34, 25, 12, 22, 11, 90};
        int[] arr2 = Arrays.copyOf(arr1, arr1.length);

        BubbleSort.bubbleSort(arr1);
        BubbleSort.bubbleSortOptimized(arr2);

        assertArrayEquals(arr1, arr2, "两种排序方法应产生相同结果");
    }
}
