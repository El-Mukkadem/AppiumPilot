package org.example.utils;

import com.jayway.jsonpath.JsonPath;
import org.apache.commons.io.FileUtils;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;

public class JsonReader {

    String JsonFileName;
    String JsonRead;
    private String dataFilePath = "src/test/java/testData/";
    //constructor
    public JsonReader(String jsonFileName) {
        this.JsonFileName = jsonFileName;
        try {
            JSONObject data = (JSONObject) new JSONParser().parse(new FileReader(dataFilePath+JsonFileName+".json"));
            JsonRead = data.toJSONString();
        } catch (Exception e) {
            System.out.println("Could not read the JSON file: " + e.getMessage());
        }
    }

    public String getJsonData(String JsonPath) {

        try{
            return com.jayway.jsonpath.JsonPath.read(JsonRead, JsonPath);
        } catch (Exception e) {
            System.out.println("Could not read the JSON file: " + e.getMessage());
            return "";
        }
    }


}
