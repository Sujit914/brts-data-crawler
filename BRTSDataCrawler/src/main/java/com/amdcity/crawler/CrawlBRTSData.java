package com.amdcity.crawler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.json.JSONArray;
import org.json.JSONObject;

import com.amdcity.common.DatabaseOperations;
import com.amdcity.common.WebClientManager;
import com.amdcity.dto.BusScheduleCode;
import com.amdcity.dto.RouteInfo;

public class CrawlBRTSData {
	
	String tokenUrl = "https://www.ahmedabadbrts.org:8081/token";
	String timeTable = "" ;
	String accessToken = null;
	String referer ="https://www.ahmedabadbrts.org/";
	WebClientManager client = new WebClientManager();
	DatabaseOperations dbClient = new DatabaseOperations();
	List<String> busRouteList = new ArrayList<>();
	static {
		WebClientManager.initWebClient();
	}
	
	public void getAuthToken() {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("grant_type", "password");
		params.put("username", "WApiUser");
		params.put("password", "tttttt");

		try {
			String response = client.getResponseWithParameters(tokenUrl, params, referer);
			System.out.println(response);

			JSONObject jsonObject = new JSONObject(response);
			accessToken = jsonObject.get("access_token").toString();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void getBusRoutePage() {
		//here I have to create a table which will pick the records based on crawl status and then
		//write the extraction part 
		
		//other way as I get the resource data directly from the api call we can directly store the data in the table.
		int[] pageList = {0,1} ;
		String routeTimeTableUrl = "https://www.ahmedabadbrts.org:8081/api/RouteTimeTable?Rows=100&Page="+ pageList[1]+""
				+ "&route=&serviceType=BRTS&routeVariant=Normal&routeCode=";
		
		String token = accessToken;
		try {
			String response = client.getResponseWithParamter(routeTimeTableUrl, null, token);
			System.out.println(response);
			JSONObject js = new JSONObject(response);
			JSONArray jsonArray = js.getJSONArray("Data");
			
			dbClient.storeRouteDataInDB(jsonArray); 
			
//			byte[] compressGZIP = Utility.compressGZIP(response);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public void getAllBusesOnRoute() {
		List<RouteInfo> allRouteIdFromDB = dbClient.getAllRouteIdFromDB();
		for (RouteInfo routeInfo : allRouteIdFromDB) {
			String routeID = routeInfo.busRouteCode();
			String url = "https://www.ahmedabadbrts.org:8081/api/BusesOnRoute?routeCode=" + routeID
					+ "&Rows=200&Page=0";
			String token = accessToken;
			try {
				String response = client.getResponseWithParamter(url, null, token);
				JSONObject js = new JSONObject(response);
				JSONArray jsonArray = js.getJSONArray("Data");

				List<JSONObject> sortedList = new ArrayList<>();
				for (int i = 0; i < jsonArray.length(); i++) {
					sortedList.add(jsonArray.getJSONObject(i));
				}

				JSONArray ja = new JSONArray(sortedList.stream()
						.sorted(Comparator.comparing(obj -> obj.getInt("busNo"))).collect(Collectors.toList()));

				dbClient.storeBusesOnRouteDataInDB(ja);
				dbClient.updateFinishStatus(routeInfo);
				// Print all using Stream API
//			        IntStream.range(0, ja.length())
//			            .mapToObj(ja::getJSONObject)
//			            .forEach(System.out::println);

			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}
	
	public void getStopsOfRouteAndTime() {
		String scheduleCode = null;

		List<BusScheduleCode> allScheduleCode = dbClient.getAllScheduleCode();
		for (BusScheduleCode busScheduleCode : allScheduleCode) {
			scheduleCode = busScheduleCode.busScheduleRouteCode();
			String stopsURL = "https://www.ahmedabadbrts.org:8081/api/StopsOnRoute?scheduleForRouteCode=" + scheduleCode
					+ "&Rows=100&Page=0";
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("scheduleForRouteCode", scheduleCode);
			params.put("Rows", "100");
			params.put("Page", "0");

			String token = accessToken;
			String referer = "https://www.ahmedabadbrts.org/";
			try {
				Thread.sleep(200);
				String response = client.getResponse(stopsURL, params, referer, null, token);
				JSONObject jo = new JSONObject(response);
				JSONArray jsonArray = jo.getJSONArray("Data");

				List<JSONObject> sortedList = new ArrayList<>();
//				for (int i = 0; i < jsonArray.length(); i++) {
//					Thread.sleep(100);
//					sortedList.add(jsonArray.getJSONObject(i));
//				}

				synchronized (jsonArray) {
					for (int i = 0; i < jsonArray.length(); i++) {
						if (!jsonArray.isNull(i)) {
							sortedList.add(jsonArray.getJSONObject(i));
						}
					}
				}
				List<JSONObject> collect = sortedList.stream()
						.sorted(Comparator.comparing(obj -> obj.getInt("sequenceNumber")))
						.collect(Collectors.toList());

				dbClient.storeStopsOnRoute(collect);
				Thread.sleep(500);
				dbClient.updateScheduleCodeTableStatus(busScheduleCode);
				System.out.println("Extraction Finished for ID :" + busScheduleCode.id());

			} catch (Exception e) {
				e.printStackTrace();
				System.out.println("Exception Occured for ID :" + busScheduleCode.id());
			}
		}
	}
	
	public static void main(String[] args) {
		CrawlBRTSData data = new CrawlBRTSData();
		data.getAuthToken();
//		data.getBusRoutePage(); 
//		data.getAllBusesOnRoute(); // need to call seprately
		data.getStopsOfRouteAndTime();
	}

}
