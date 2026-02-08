import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class DataStructure {

   // 1. Reverse an array in-place
   static void reverse(int[] arr) {
       int l = 0, r = arr.length - 1;
       while (l < r) {
           int temp = arr[l];
           arr[l++] = arr[r];
           arr[r--] = temp;
       }
   }
// 2. Second largest element in array
static int secondLargest(int[] arr) {
    int max = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
    for (int n : arr) {
        if (n > max) {
            second = max;
            max = n;
        } else if (n > second && n != max) {
            second = n;
        }
    }
    return second;
}
// 3. Remove duplicates from sorted array
static int removeDuplicates(int[] arr) {
    int index = 1;
    for (int i = 1; i < arr.length; i++) {
        if (arr[i] != arr[i - 1]) {
            arr[index++] = arr[i];
        }
    }
    return index;
}
//4. Rotate array by K positions
static void rotate(int[] arr, int k) {
    k %= arr.length;
    reverse(arr, 0, arr.length - 1);
    reverse(arr, 0, k - 1);
    reverse(arr, k, arr.length - 1);
}

    static void reverse(int[] arr, int l, int r) {
        while (l < r) {
            int t = arr[l];
            arr[l++] = arr[r];
            arr[r--] = t;
        }
    }
//5. Find missing number (1 to N)
static int missingNumber(int[] arr, int n) {
    int sum = n * (n + 1) / 2;
    for (int num : arr) sum -= num;
    return sum;
}
//6. Check anagram
static boolean isAnagram(String a, String b) {
    if (a.length() != b.length()) return false;
    int[] freq = new int[26];
    for (char c : a.toCharArray()) freq[c - 'a']++;
    for (char c : b.toCharArray()) freq[c - 'a']--;
    for (int f : freq) if (f != 0) return false;
    return true;
}
//7. First non-repeating character
static char firstNonRepeating(String s) {
    Map<Character, Integer> map = new LinkedHashMap<>();
    for (char c : s.toCharArray())
        map.put(c, map.getOrDefault(c, 0) + 1);

    for (var e : map.entrySet())
        if (e.getValue() == 1) return e.getKey();

    return '_';
}
//8. Pair with given sum
static void pairSum(int[] arr, int target) {
    Set<Integer> set = new HashSet<>();
    Set<String> pairSet = new HashSet<>();
    for (int n : arr) {
        if (set.contains(target - n)) {
            pairSet.add(n + ", " + (target - n));
        }
        set.add(n);
    }
}
//9. Move zeroes to end
static void moveZeroes(int[] arr) {
    int index = 0;
    for (int n : arr)
        if (n != 0) arr[index++] = n;
    while (index < arr.length)
        arr[index++] = 0;
}
// 10. Longest common prefix
static String lcp(String[] strs) {
    String prefix = strs[0];
    for (int i = 1; i < strs.length; i++) {
        while (!strs[i].startsWith(prefix))
            prefix = prefix.substring(0, prefix.length() - 1);
    }
    return prefix;
}
//
}
