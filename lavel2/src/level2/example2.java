package level2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class example2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Map<String,List<String>>movies2025_db=new HashMap<>();
Map<String,List<String>>movies2024_db=new HashMap<>();
Map<String,List<String>>movies2023_db=new HashMap<>();

List<String>chava_list=Arrays.asList("vk","sk","rk","jk");
List<String>animla_list=Arrays.asList("rk","sk","vk","dp");

movies2025_db.put("chava", chava_list);
movies2024_db.put("animal", animla_list);


Map<Integer,Map<String,List<String>>>allmovies_db=new HashMap<>();
allmovies_db.put(2025,movies2025_db);
allmovies_db.put(2024, movies2024_db);
System.out.println(allmovies_db);

	}

}
