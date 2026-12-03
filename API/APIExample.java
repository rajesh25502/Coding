
package API;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;
import java.util.stream.Collectors;


public class APIExample {


	private static final String RESTURL = "https://jsonmock.hackerrank.com/api/food_outlets";

	public static List<String> getRelevantFoodOutlets(String city, int maxCost)
	{
		int page = 1;
		List<String> cityList = new ArrayList<>();
		try {
			cityList = getCities(city, page ,maxCost);
		} catch (Exception e) {
			System.out.println("Exception "+e);
		}
		return cityList;
	}

	public static List<String> getCities(String city, int page, int maxcost) throws Exception {

		List<String> cityList = new ArrayList<>();
		String cityName = null;
		String response = getResponsePerPage(RESTURL,city, page);

		JsonObject jsonResponse = new Gson().fromJson(response, JsonObject.class);
		int totalPages = jsonResponse.get("total_pages").getAsInt();
		JsonArray data = jsonResponse.getAsJsonArray("data");

		for (JsonElement e : data) {
			if(e.getAsJsonObject().get("estimated_cost").getAsInt() < maxcost) {
				cityName = e.getAsJsonObject().get("name").getAsString();
				System.out.println("cityName "+cityName);
				cityList.add(cityName);
			}

		}
		return totalPages==page? cityList : getCities(city, page+1, maxcost);
	}

	public static String getResponsePerPage(String endpoint,String city, int page) throws IOException{

		String newurl = endpoint+"?city="+city+"&page="+page;
		System.out.println("New Url "+newurl);
		URL url = new URL(newurl);
		HttpURLConnection con = (HttpURLConnection) url.openConnection();
		con.setRequestMethod("GET");
		con.addRequestProperty("Content-Type", "application/json");

		int status = con.getResponseCode();
		if(status<200 || status>=300) {
			throw new IOException("Error in reading data with status:"+status);
		}

		BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
		String response;
		StringBuilder sb = new StringBuilder();
		while((response = br.readLine())!=null) {
			sb.append(response);
		}

		br.close();
		con.disconnect();

		return sb.toString();
	}

	public static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {
		//SpringApplication.run(PracticeProgramApplication.class, args);

		// https://fakestoreapi.com/products?id=1

//		List<Integer> list=new ArrayList<>();
//		list.add(1);
//		list.add(2);
//		list.add(1);
//		list.add(3);
//		list.add(4);
//		list.add(5);
//		list.add(2);
//
//		Set<Integer> set=new HashSet<>();
//		List<Integer> result=list.stream().filter(a-> !set.add(a)).collect(Collectors.toList());
//
//		System.out.println(result);

		//.findByFirstName("name")

		String city = "Seattle";

		int maxCost = 200;

		List<String> result = getRelevantFoodOutlets(city, maxCost);

		for (int i = 0; i < result.size(); i++) {

			System.out.println(result.get(i));
			if (i != result.size() - 1) {
				System.out.println("\n");
			}
		}

		Integer[] arr={1,2,3,-5,6,-3,2,1};
		Arrays.sort(arr,Collections.reverseOrder());
		System.out.println(Arrays.toString(arr));

		HttpRequest request= HttpRequest.newBuilder()
				.uri(new URI("https://jsonmock.hackerrank.com/api/inventory?barcode=74002423"))
				.GET()
				.build();

		HttpClient httpClient=HttpClient.newHttpClient();
		HttpResponse<String> response=httpClient.send(request, HttpResponse.BodyHandlers.ofString());

		System.out.println(response.body());

		JsonObject jsonResponse = new Gson().fromJson(response.body(), JsonObject.class);
		System.out.println(jsonResponse.get("data"));

		JsonArray data=jsonResponse.getAsJsonArray("data");
		System.out.println("Fetched to data ");

		int price=0;
		int discount=0;
		int i=0;
		for (Object o : data) {
			JsonObject jsonDataItem = (JsonObject) o;
			price = jsonDataItem.get("price").getAsInt();
			discount = jsonDataItem.get("discount").getAsInt();
		}
		System.out.println("price "+price);
		System.out.println("discount "+discount);
		double disc=((float)discount/100)*(float) price;
		System.out.println("discount "+disc);
		System.out.println("Final price is : "+(price-disc));

		HttpRequest request1= HttpRequest.newBuilder()
				.uri(new URI("https://fakestoreapi.com/products"))
				.GET()
				.build();

		HttpClient httpClient1=HttpClient.newHttpClient();
		HttpResponse<String> response1=httpClient1.send(request1, HttpResponse.BodyHandlers.ofString());
		System.out.println("Result fetched");
		JsonArray jsonResp = new Gson().fromJson(response1.body(), JsonArray.class);
		System.out.println("Fetched to array");
		for (Object o : jsonResp) {
			JsonObject jsonDataItem = (JsonObject) o;
			System.out.println(jsonDataItem);
		}
		System.out.println(response1.body());

		/*
		GET		/products
		GET		/products/1
		GET		/products/categories
		GET		/products/category/jewelery
		GET		/carts?userId=1
		GET		/products?limit=5
		POST	/products
		PUT		/products/1
		PATCH	/products/1
		DELETE	/products/1
		 */
	}

}


//class TestExample
//{
//	public void show()
//	{
//
//	}
//	public void show(int id) {
//		System.out.println("Value is of id :" + id);
//	}
//	public void show(int id, String name,List<String> list)
//	{
//
//	}
//}

//class CustomLogger
//{
//	public static void main(String args[])
//	{
//
//		Integer[] arr={1,2,3,-5,6,-3,2,1};
//		Arrays.sort(arr,Collections.reverseOrder());
//
////		TestExample test=new TestExample();
////		Method[] methods=test.getClass().getDeclaredMethods();
////
////		for(Method method:methods)
////		{
////			if(method.getName().equals("show"))
////			{
////				System.out.println("Show methos with no argument is called");
////			}
////		}
//	}
//
//}