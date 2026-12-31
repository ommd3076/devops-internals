package mv1;
import java.io.FileReader;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
public class readjson {

	public static void main(String[] args) throws Exception {
		JSONParser parser = new JSONParser();
		try (FileReader reader = new FileReader("JSON/student.json")) {
			JSONObject obj = (JSONObject) parser.parse(reader);
			System.out.println("Firstname: " + obj.get("Fname"));
			System.out.println("Lastname: " + obj.get("Lname"));
		}
	}

}
