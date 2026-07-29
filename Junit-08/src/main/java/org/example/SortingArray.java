package org.example;

import java.util.Arrays;

public class SortingArray {
    public int[] sortingArray(int[] array){
        for(int i =1 ; i<=100000; i++) {
            Arrays.sort(array);
        }
        return array;
    }
}
