package lab4;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(StreamTasks.average(List.of(1, 2, 3, 4)));          // 2.5
        System.out.println(StreamTasks.upperWithPrefix(List.of("a", "b")));     // [_new_A, _new_B]
        System.out.println(StreamTasks.uniqueSquares(List.of(1, 2, 2, 3)));     // [1, 9]
        System.out.println(StreamTasks.last(List.of(1, 2, 3)));                 // 3
        System.out.println(StreamTasks.sumEven(new int[]{1, 2, 3, 4}));         // 6
        System.out.println(StreamTasks.toMap(List.of("ab", "cd")));              // {a=b, c=d}
    }
}