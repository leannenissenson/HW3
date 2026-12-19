package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;

import java.util.HashMap; //Added 
import java.util.Collections;
import java.util.Comparator;//Added 
import java.util.ArrayList; //Added 

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> CountsString = new HashMap();
		
		Map<Character, Integer> ProcessedDicts = new HashMap<Character, Integer>(); 
		for (int i=0; i<mapsList.size(); i++) {
			for (Character chr : mapsList.get(i).keySet()) {
				if (!CountsString.containsKey(chr)) {
					CountsString.put(chr, new HashMap()); 
				}

				
				
				for (String string : mapsList.get(i).get(chr)) {
					if (!CountsString.get(chr).containsKey(string)) {
						CountsString.get(chr).put(string, 0); 
					}
					CountsString.get(chr).put(string, CountsString.get(chr).get(string)+1); 
				}
			}

		}


			for (Character chr : CountsString.keySet()) {
				
				int max = 0; 

				for (String string : CountsString.get(chr).keySet() ) {
					if (max<CountsString.get(chr).get(string)) {
						max = CountsString.get(chr).get(string); 
					}
				}

				ProcessedDicts.put(chr, max); 
			}


		return ProcessedDicts; 
	
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> lstSorted = new ArrayList<Integer>(lst); 
		class Compare<Integer> implements Comparator<Integer>{
			public int compare(Integer x, Integer y) {
				if (Math.cos((int)x%p) < Math.cos((int)y%p)) {
					return -1; 
				}
				if (Math.cos((int)x%p) == Math.cos((int)y%p)) {
					return 0; 
				}
				return 1;
			}
		}

		Collections.sort(lstSorted, new Compare<Integer>()); 
		return lstSorted; 
		
	}
}
