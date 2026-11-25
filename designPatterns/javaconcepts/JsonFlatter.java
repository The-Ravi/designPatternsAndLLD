package javaconcepts;

import java.util.LinkedHashMap;
import java.util.Map;

public class JsonFlatter {
    

   private static Map<String, Object> flattenJson(Map<String, Object> json){

	Map<String, Object> result = new LinkedHashMap<>();

	solve(json, "", result);

	return result;


}


private static void solve(Map<String, Object> json, String prefix, Map<String, Object> result){
	
	for(Map.Entry<String, Object> entry : json.entrySet()){

		String key = entry.getKey();

		Object value = entry.getValue();

		String newKey = prefix.isEmpty() ? key : prefix +"."+key;

		if(value instanceof Map){
			solve(json, newKey, result);
		}else{
			result.put(newKey, value);
		}

	}
	
}
