package level2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Map<String,List<String>>movies_db=new HashMap<>();
List<String>Chhava_list=Arrays.asList("vk","rm","rs","ak");
List<String>animal_list=Arrays.asList("rk","mk","ak","bd");
List<String>sairat_list=Arrays.asList("ar","pr","ad","sf");

movies_db.put("chhava", Chhava_list);
movies_db.put("Animla", animal_list);
movies_db.put("sairat", sairat_list);

Set<String>m_name=movies_db.keySet();
System.out.println(m_name);

for(String names:movies_db.keySet()) {
System.out.println(names+"---------->"+movies_db.get(names));

for(String s:movies_db.get(names)) {
	System.out.println(s);
	if(s.equals("vk")) {
//		System.out.println(names);
	
}

	}

	}
}
}
