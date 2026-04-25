import java.net.*;
import java.io.*;

public class Main {
public static void main(String[] args) {
try {
URL url = new URL("http://localhost:8082/ci?p=1000&r=5&t=2");
HttpURLConnection con = (HttpURLConnection) url.openConnection();
con.setRequestMethod("GET");

BufferedReader in = new BufferedReader(
new InputStreamReader(con.getInputStream()));

String line;
while ((line = in.readLine()) != null) {
System.out.println("Compound Interest Result: " + line);
}
in.close();
} catch (Exception e) {
e.printStackTrace();
}
}
}