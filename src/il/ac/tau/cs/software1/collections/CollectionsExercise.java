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
		// For every character: in how many dictionaries it is mapped to each string
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dictionary : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dictionary.entrySet()) {
				Map<String, Integer> stringCounts = counts.computeIfAbsent(entry.getKey(), key -> new HashMap<>());
				for (String s : entry.getValue()) {
					stringCounts.put(s, stringCounts.getOrDefault(s, 0) + 1);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			int max = 0;
			for (int count : entry.getValue().values()) {
				max = Math.max(max, count);
			}
			result.put(entry.getKey(), max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		// Collections.sort is stable, so numbers with the same remainder keep their order
		Collections.sort(result, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		});
		return result;
	}
}
