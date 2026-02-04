import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.MalformedInputException;

public class GithubActivity {
    public static void main(String[] args) throws Exception {
        if(args.length < 1){
            System.out.println("No arguments provided");
            return ;
        }

        
        String username = args[0];

        String display = "curl https://api.github.com/users/"+username+"/events";
        System.out.println(display);
    }
}
