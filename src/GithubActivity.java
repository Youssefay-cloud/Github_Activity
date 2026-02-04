import java.io.FileReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.MalformedInputException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;


public class GithubActivity {
    public static void main(String[] args) throws Exception {
        // Check if username argument is provided
        if(args.length < 1){
            System.out.println("No arguments provided");
            return ;
        }

        String username = args[0];

        // Create HTTP Client to ask Github API
        HttpClient client = HttpClient.newHttpClient();
        // Create HTTP Request to get user events
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.github.com/users/"+username+"/events"))
            .GET()
            .build();
        
        try{
            // Send the request and get the response
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            // Check if the response status code is 200 (OK)
            if(response.statusCode() == 200){
                parseJson(response.body());
            }else{
                System.out.println("Error: " + response.statusCode() );
            }
        }catch(Exception e){
            e.printStackTrace();
        }   
    }

    // Method to parse JSON response and print it nicely
    private static void parseJson(String jsonBody) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(jsonBody);

            // This prints the entire JSON with nice indentation
            System.out.println(root.toPrettyString()); 

            } catch (Exception e) {
            System.out.println("Error parsing JSON: " + e.getMessage());
        }
    }

}
