package pt.mj.igfej.auto.utils;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
//import java.io.StringReader;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;

//import com.google.gson.json.Json;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import javax.net.ssl.HttpsURLConnection;

import application.properties.AppProperties;
import org.apache.log4j.Logger;


public class VerifyRecaptcha {

	public static final String url = "https://www.google.com/recaptcha/api/siteverify";
	//public static final String url = "https://testes.automovelonline.mj.pt/AutoOnline/gets.jsp";
	//public static final String secret = "6LfqUBEUAAAAALe3t-hx2NNnxQQFmZeWdLMy8-F7";
	private final static String USER_AGENT = "Mozilla/5.0";

	public static boolean verify(String gRecaptchaResponse) throws IOException {
		Logger logger = Logger.getLogger("RECAPTCHA");
		if (gRecaptchaResponse == null || "".equals(gRecaptchaResponse)) {
			return false;
		}

		try{
			AppProperties app = new AppProperties();
			String recaptcha_secret= app.getPropertyValue("RECAPTCHA_SECRET");
			URL obj = new URL(url);
			HttpsURLConnection con;
			String proxy_addr= app.getPropertyValue("PROXY_ADDRESS");
			if (proxy_addr!=null) {
				int proxy_port= Integer.parseInt(app.getPropertyValue("PROXY_PORT"));
				//Proxy instance, setup in autoonline.properties
				Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxy_addr, proxy_port));
				con = (HttpsURLConnection) obj.openConnection(proxy);
			} else con = (HttpsURLConnection) obj.openConnection();

			// add request header
			con.setRequestMethod("POST");
			con.setRequestProperty("User-Agent", USER_AGENT);
			con.setRequestProperty("Accept-Language", "en-US,en;q=0.5");

			String postParams = "secret=" + recaptcha_secret + "&response=" + gRecaptchaResponse;

			// Send post request
			con.setDoOutput(true);
			DataOutputStream wr = new DataOutputStream(con.getOutputStream());
			wr.writeBytes(postParams);
			wr.flush();
			wr.close();

			int responseCode = con.getResponseCode();
//			logger.error("DDEBUG RECAPTCHA Sending 'POST' request to URL : " + url);
//			logger.error("DDEBUG RECAPTCHA Post parameters : " + postParams);
//			logger.error("DDEBUG RECAPTCHA Response Code : " + responseCode);

			BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
			String inputLine;
			StringBuffer response = new StringBuffer();

			while ((inputLine = in.readLine()) != null) {
				response.append(inputLine);
			}
			in.close();

			// print result
//			logger.error("DDEBUG RECAPTCHA Response:"+response.toString());

			//parse JSON response and return 'success' value
			JsonParser parser = new JsonParser();
			JsonElement element = parser.parse(response.toString());
			//if(element.isJsonObject()) {
			JsonObject jsonObject = element.getAsJsonObject();
			// JsonObject data = jsonObject.getAsJsonObject("data");
			//JsonReader jsonReader = Json.createReader(new StringReader(response.toString()));
			//JsonObject jsonObject = jsonReader.readObject();
			//jsonReader.close();
			//logger.error("DDEBUG RECAPTCHA OK");
			return jsonObject.get("success").getAsBoolean();
			//getAsBoolean("success");
		}catch(Exception e){
			e.printStackTrace();
			logger.error("DDEBUG RECAPTCHA Exception:"+e.toString());
			return false;
		}
	}
}