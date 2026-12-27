package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character, Integer> res = new HashMap<Character, Integer>();
		Map<Character, Map<String, Integer>> counts = new HashMap<Character, Map<String, Integer>>();

		for( int i = 0; i < mapsList.size(); i++){
			Map<Character, Set<String>> dict = mapsList.get(i);
			for (Character c : dict.keySet()){
				if (!res.containsKey(c)){
					res.put(c, 0);
					counts.put(c, new HashMap<String, Integer>());
				}
				Map<String, Integer> countsOfC = counts.get(c);
				for (String s : dict.get(c)){
					int count = countsOfC.getOrDefault(s, 0) + 1;
					countsOfC.put(s, count);
					if (count > res.get(c)){
						res.put(c, count);
					}
				}
			}
		}
		return res;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> res = new ArrayList<Integer>(lst);
		Collections.sort(res, new Comparator<Integer>(){
			@Override
			public int compare(Integer a, Integer b){
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		});
		return res;
	}
}
