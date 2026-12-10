import com.wajid.algorithms.HeapSort;
import com.wajid.algorithms.InsertionSort;
import com.wajid.cocomo.CocomoModel;
import com.wajid.comparator.Person;
import com.wajid.comparator.PersonComparators;
import com.wajid.text.WordCounter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Dependency-free unit test runner covering every module in java_repo.
 */
public final class TestSuite {

    private TestSuite() {
    }

    public static void main(String[] args) {
        testHeapSort();
        testInsertionSort();
        testPersonComparators();
        testWordCounter();
        testCocomoModel();
        System.out.println("All Java tests passed (5/5 test groups).");
    }

    private static void testHeapSort() {
        String[] strings = {"88", "81", "01", "Alice", "Aaron"};
        HeapSort.sort(strings);
        assertArrayEquals(new String[]{"01", "81", "88", "Aaron", "Alice"}, strings, "HeapSort strings");

        Integer[] ints = {-5, 42, 0, -5, 17, 3};
        HeapSort.sort(ints);
        assertArrayEquals(new Integer[]{-5, -5, 0, 3, 17, 42}, ints, "HeapSort integers");

        Integer[] single = {9};
        HeapSort.sort(single);
        assertArrayEquals(new Integer[]{9}, single, "HeapSort single element");

        Integer[] empty = {};
        HeapSort.sort(empty);
        assertTrue(empty.length == 0, "HeapSort empty array");
    }

    private static void testInsertionSort() {
        int[] nums = {-10, 0, -3, 5, 2, -10};
        InsertionSort.sort(nums);
        assertTrue(
                Arrays.equals(new int[]{-10, -10, -3, 0, 2, 5}, nums),
                "InsertionSort int[] failed: " + Arrays.toString(nums)
        );

        int[] empty = {};
        InsertionSort.sort(empty);
        assertTrue(empty.length == 0, "InsertionSort empty int[]");

        String[] words = {"pear", "Apple", "banana"};
        InsertionSort.sort(words, String.CASE_INSENSITIVE_ORDER);
        assertArrayEquals(new String[]{"Apple", "banana", "pear"}, words, "InsertionSort comparator");
    }

    private static void testPersonComparators() {
        List<Person> people = new ArrayList<>(List.of(
                new Person(43, "Ramzan"),
                new Person(14, "Ramiz"),
                new Person(21, "Basit"),
                new Person(19, "Ramiz")
        ));

        people.sort(PersonComparators.byNameThenAge());
        assertEquals("Basit", people.get(0).getName(), "First sorted name");
        assertEquals("Ramiz", people.get(1).getName(), "Full string compare Ramiz < Ramzan (index 1)");
        assertEquals(14, people.get(1).getAge(), "Age tie-break younger first");
        assertEquals(19, people.get(2).getAge(), "Age tie-break older second");
        assertEquals("Ramzan", people.get(3).getName(), "Full string compare Ramiz < Ramzan (index 3)");

        people.sort(PersonComparators.byAge());
        assertEquals(14, people.get(0).getAge(), "byAge youngest");
        assertEquals(43, people.get(3).getAge(), "byAge oldest");
    }

    private static void testWordCounter() {
        String text = "The cat sat near a scatter plot; Cat and C++ code ran on C++.";
        assertEquals(2, WordCounter.countOccurrences(text, "cat"), "Whole-word case-insensitive count excludes scatter");
        assertEquals(2, WordCounter.countOccurrences(text, "C++"), "Special regex chars C++ handled safely");

        Map<String, Integer> freqs = WordCounter.wordFrequencies("Java java c++");
        assertEquals(Integer.valueOf(2), freqs.get("java"), "Frequency map java");
        assertEquals(Integer.valueOf(1), freqs.get("c++"), "Frequency map c++");
    }

    private static void testCocomoModel() {
        double eps = 1e-6;
        CocomoModel.Estimate org = CocomoModel.estimate(10.0, CocomoModel.ProjectMode.ORGANIC);
        double expectedOrgEffort = 2.4 * Math.pow(10.0, 1.05);
        double expectedOrgTime = 2.5 * Math.pow(expectedOrgEffort, 0.38);
        assertNear(expectedOrgEffort, org.getEffortPersonMonths(), eps, "Organic effort");
        assertNear(expectedOrgTime, org.getDevelopmentMonths(), eps, "Organic time");
        assertNear(expectedOrgEffort / expectedOrgTime, org.getAverageStaff(), eps, "Organic staff");

        CocomoModel.Estimate semi = CocomoModel.estimate(32.0, CocomoModel.ProjectMode.SEMI_DETACHED);
        double expectedSemiEffort = 3.0 * Math.pow(32.0, 1.12);
        assertNear(expectedSemiEffort, semi.getEffortPersonMonths(), eps, "Semi-Detached effort");

        CocomoModel.Estimate emb = CocomoModel.estimate(50.0, CocomoModel.ProjectMode.EMBEDDED);
        double expectedEmbEffort = 3.6 * Math.pow(50.0, 1.20);
        assertNear(expectedEmbEffort, emb.getEffortPersonMonths(), eps, "Embedded effort");

        boolean threw = false;
        try {
            CocomoModel.estimate(0.0, CocomoModel.ProjectMode.ORGANIC);
        } catch (IllegalArgumentException expected) {
            threw = true;
        }
        assertTrue(threw, "Zero KLOC must throw IllegalArgumentException");
    }

    private static void assertTrue(boolean condition, String msg) {
        if (!condition) {
            throw new AssertionError(msg);
        }
    }

    private static void assertEquals(Object expected, Object actual, String msg) {
        if (!java.util.Objects.equals(expected, actual)) {
            throw new AssertionError(msg + " | expected=" + expected + " actual=" + actual);
        }
    }

    private static void assertArrayEquals(Object[] expected, Object[] actual, String msg) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(
                    msg + " | expected=" + Arrays.toString(expected) + " actual=" + Arrays.toString(actual)
            );
        }
    }

    private static void assertNear(double expected, double actual, double eps, String msg) {
        if (Math.abs(expected - actual) > eps) {
            throw new AssertionError(msg + " | expected=" + expected + " actual=" + actual);
        }
    }
}
