import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamPractice {

    //31. Find all even numbers
    List<Integer> evens = list.stream()
            .filter(n -> n % 2 == 0)
            .toList();


    //32. Remove duplicate elements
    List<Integer> unique = list.stream()
            .distinct()
            .toList();
//33. Find max and min
int max = list.stream().max(Integer::compareTo).get();
    int min = list.stream().min(Integer::compareTo).get();


    //34. Frequency of each element
    Map<Integer, Long> freq =
            list.stream()
                    .collect(Collectors.groupingBy(
                            Function.identity(),
                            Collectors.counting()));

    //35. Sort ascending & descending
    List<Integer> asc = list.stream().sorted().toList();

    List<Integer> desc = list.stream()
            .sorted(Comparator.reverseOrder())
            .toList();

    //36. Second highest number
    int secondHighest =
            list.stream()
                    .distinct()
                    .sorted(Comparator.reverseOrder())
                    .skip(1)
                    .findFirst()
                    .get();
//37. Convert strings to uppercase
List<String> upper =
        list.stream()
                .map(String::toUpperCase)
                .toList();


//38. First non-repeating element
Integer firstUnique =
        list.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

//39. Group strings by length
Map<Integer, List<String>> grouped =
        list.stream()
                .collect(Collectors.groupingBy(String::length));


//40. Join strings with comma
String result =
        list.stream()
                .collect(Collectors.joining(","));


//44. Numbers starting with digit 1
List<Integer> startsWithOne =
        list.stream()
                .filter(n -> String.valueOf(n).startsWith("1"))
                .toList();

//  45. Partition even and odd
Map<Boolean, List<Integer>> partition =
        list.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
//46. Longest string
String longest =
        list.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("");
    //48. Find duplicate elements
    Set<Integer> duplicates =
            list.stream()
                    .filter(n -> Collections.frequency(list, n) > 1)
                    .collect(Collectors.toSet());
//50. Sum using reduce
int sum =
        list.stream()
                .reduce(0, Integer::sum);

}
