package API; /******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
// import com.google.gson.Gson;
// import com.google.gson.JsonArray;
// import com.google.gson.JsonElement;
// import com.google.gson.JsonObject;

//import com.google.gson.*;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;


public class API
{
	public static void fun() throws IOException{
	    
        URL url = new URL("https://jsonmock.hackerrank.com/api/inventory?barcode=74002423");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.addRequestProperty("Content-Type", "application/json");

        int status = con.getResponseCode();
        if(status<200 || status>=300) {
            throw new IOException("Error in reading data ");
        }
       

        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String response;
        StringBuilder sb = new StringBuilder();
        while((response = br.readLine())!=null) {
            sb.append(response);
        }
        String resp=sb.toString();
        System.out.println(resp);
        br.close();
        con.disconnect();
        
       
       
       
        

        // JsonObject jsonResponse = new Gson().fromJson(resp, JsonObject.class);
        // int totalPages = jsonResponse.get("total_pages").getAsInt();
        // JsonArray data = jsonResponse.getAsJsonArray("data");

        // int price = data.getAsJsonObject().get("price").getAsString();
        // System.out.println("price "+price);
                
	}
    // class Result
    // {
    //     private int page;
    //     private int per_page; 
    //     private int total;
    //     private int total_pages;
    //     private Data data;
    //     class Data{
    //         private String barcode;
    //         private String item;
    //         private String category;
    //         private int price;
    //         private int discount;
    //         private int available;
    //     }
    // }
}
