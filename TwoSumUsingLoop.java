import java.util.*;

public class TwoSumUsingLoop {

    public static void main(String[] args) {

        int[] arr = {5,8,3,4,11,6,-3,7,-4};
        int target = -7;

        List<Integer> l = new ArrayList<>();

        for(int i = 0; i < arr.length; i++) {
            for(int j = i + 1; j < arr.length; j++) {

                if(arr[i] + arr[j] == target) {
                    l.add(i);
                    l.add(j);
                    break;
                }
            }
            if(!l.isEmpty()) {
                break;
            }
        }

        System.out.println(l);
    }
}