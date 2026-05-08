package javaprogramming;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class MyDuplicateElements {
		public static class RemoveDuplicatesStream {
	    public static int[] removeDuplicates(int[] input) {
	        return Arrays.stream(input).distinct().toArray();
	    }

	    public static void main(String[] args) {
	        int[] input1 = {2, 3, 6, 6, 8, 9, 10, 10, 10, 12, 12};
	        int[] output = removeDuplicates(input1);
	        for (int i : output) {
	            System.out.print(i + " ");
	        }
	    }}}
