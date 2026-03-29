import java.util.*;

public class TwoSumUsingHashing {

	public static void main(String[] args) {
		
		int[] arr = {5,8,3,4,11,6,-3,7,-4};
		List l  = new ArrayList<>();
		HashMap<Integer,Integer> map = new HashMap<>();
		int x=0;
		int target = -7;
		
		for(int i=0; i<arr.length; i++) {
			x = target - arr[i];
			
			if(map.containsKey(x)) {
				l.add(map.get(x));
				l.add(i);
//				System.out.println("index is: " +"[" + map.get(x) +"," +i + "]");
//				return;
				break;
			}
			
			map.put(arr[i],i );

		}
		System.err.println(l);

	}

}