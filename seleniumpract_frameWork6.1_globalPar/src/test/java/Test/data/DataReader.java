package Test.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	
	/*public List<HashMap<String, String>> getJsondatetoMap() {
	String jsoncontent=	FileUtils.readFileToString(
	new File(System.getProperty("user.dir")+"//src//test//java//Test//data//purchaseorder.json"),
			StandardCharSets.UTF_8);
	}
// string to hashmap - add dependency Jackson Datbind
	
	ObjectMapper mapper = new ObjectMapper();
	List<HashMap<String,String>> data = mapper.readValue(JsonContent, new TypeReference <List<HashMap<String,String>>>()
	{});
		return data;
	}
}*/
	//below code used in baseTest
	
	/*public List<HashMap<String, String>> getJsondatetoMap() throws IOException {
        // Read JSON file content into a String
        String jsonContent = FileUtils.readFileToString(
            new File(System.getProperty("user.dir") + "/src/test/java/Test/data/purchaseorder.json"),
            StandardCharsets.UTF_8
        );

        // Convert JSON string to List<HashMap<String, String>>
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data = mapper.readValue(
            jsonContent,
            new TypeReference<List<HashMap<String, String>>>() {}
        );

        return data;
	}*/
}
	
	
