import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class HashingPractice {
    // 21. First repeating element
    static int firstRepeating(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int i = arr.length - 1; i >= 0; i--) {
            if (set.contains(arr[i])) return arr[i];
            set.add(arr[i]);
        }
        return -1;
    }
    //22. Character frequency
    static Map<Character, Integer> charFrequency(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);
        return map;
    }
    //23. Contains duplicates
    static boolean hasDuplicate(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int n : arr)
            if (!set.add(n)) return true;
        return false;
    }
//24. Intersection of arrays
static Set<Integer> intersection(int[] a, int[] b) {
    Set<Integer> set = new HashSet<>();
    Set<Integer> result = new HashSet<>();
    for (int n : a) set.add(n);
    for (int n : b)
        if (set.contains(n)) result.add(n);
    return result;
}
//25. Majority element (> N/2)
static int majority(int[] arr) {
    int count = 0, candidate = 0;
    for (int n : arr) {
        if (count == 0) candidate = n;
        count += (n == candidate) ? 1 : -1;
    }
    return candidate;
}
//


}
