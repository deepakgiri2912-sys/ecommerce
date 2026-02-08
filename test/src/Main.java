import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        List<Integer> salaries = Arrays.asList(70000, 85000, 60000, 90000, 75000, 85000);
        List<Integer> shortedSalaries=salaries.stream().sorted().collect(Collectors.toList());
                System.out.println(shortedSalaries);
    }
}