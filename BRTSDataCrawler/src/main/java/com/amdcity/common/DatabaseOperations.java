package com.amdcity.common;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import com.amdcity.dto.BusScheduleCode;
import com.amdcity.dto.RouteInfo;

public class DatabaseOperations {

//	public void updateTable() {
//		
//			String query = "Select bus_route_number, bus_route_code FROM source_crawler.d_bus_route_data WHERE bus_route_number=? ";
//			String routeId = null;
//			String routeCode = null;
//			List<String> routeData = new ArrayList<>();
//			try (Connection con = DatabaseUtility.getLocalConnection()) {
//				PreparedStatement ps = con.prepareStatement(query);
//				for (String busRouteId : busRouteList) {
//					ps.setString(1, busRouteId);
//					ResultSet rs = ps.executeQuery();
//					if (rs.next()) {
//						routeId = rs.getString("bus_route_number");
//						routeCode = rs.getString("bus_route_code");
//						routeData.add(routeId + "/" + routeCode);
//					}
//				}
//
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		}

	public void storeRouteDataInDB(JSONArray jsonArray) {
		String query = "Insert into source_crawler.d_brts_route_data (parent_id,root_id,city, bus_routeid, bus_route_code,bus_route_name, start_stop, end_stop, start_stop_code,end_stop_code) "
				+ "values (0,0,'ahmedabad',?,?,?,?,?,?,?) "
				+ "ON DUPLICATE KEY UPDATE parent_id=0, root_id=0,city='ahmedabad', bus_routeid=?, bus_route_code=?, bus_route_name=?, start_stop=?, end_stop=?, start_stop_code=?, end_stop_code=? ";

		try (Connection con = DatabaseUtility.getLocalConnection()) {
			PreparedStatement ps = con.prepareStatement(query);
			for (int j = 0; j < jsonArray.length(); j++) {
				int i = 1;

				ps.setObject(i++, jsonArray.getJSONObject(j).get("routeId"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("routeCode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("route"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("startName"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("endName"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("startStopCode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("endStopCode"));

				ps.setObject(i++, jsonArray.getJSONObject(j).get("routeId"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("routeCode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("route"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("startName"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("endName"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("startStopCode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("endStopCode"));
				ps.addBatch();
			}
			ps.executeBatch();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

//    "routeCode": "1D",     //bus_routeid
//    "Shift": null,
//    "runCode": "1/MG01",     //bus_run_code
//    "lastStopName": "Maninagar",
//    "lastStopCode": 270,
//    "schedulecode": "1/MG01",   //schedule_code
//    "dutyCode": null,
//    "ScheduleForRouteId": 1296,
//    "firstStopName": "Maninagar",
//    "tripSeqNumber": null,
//    "firstStopCode": 57,
//    "routeName": "Maninagar - Ghuma Gam",
//    "routeVariant": "NORMAL",
//    "scheduleForRouteCode": "6312695",  //schedule_for_route_code
//    "startTime": "06:00:00",
//    "stopTime": "06:50:00",
//    "busNo": 1,
//    "routeDestination": "Ghuma Gam"
//	

	public void storeBusesOnRouteDataInDB(JSONArray jsonArray) {
		String query = "INSERT INTO source_crawler.d_brts_busesonroute_data (parent_id,root_id,city, bus_routeid, bus_run_code, schedule_code, bus_route_name, schedule_for_route_code ,bus_no, start_stop, end_stop, start_stop_code,end_stop_code, bus_start_time, bus_end_time) "
				+ "values (0,0,'ahmedabad',?,?,?,?,?,?,?,?,?,?,?,?) "
				+ "ON DUPLICATE KEY UPDATE parent_id=0, root_id=0,city='ahmedabad', bus_routeid=?, bus_run_code=?, schedule_code=?, bus_route_name=?, schedule_for_route_code=?, bus_no=?, start_stop=?, end_stop=?, start_stop_code=?, end_stop_code=?, bus_start_time=?, bus_end_time=?";

		try (Connection con = DatabaseUtility.getLocalConnection()) {
			PreparedStatement ps = con.prepareStatement(query);
			for (int j = 0; j < jsonArray.length(); j++) {
				int i = 1;

				ps.setObject(i++, jsonArray.getJSONObject(j).get("routeCode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("runCode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("schedulecode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("routeName"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("scheduleForRouteCode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("busNo"));
				ps.setObject(i++, null);
				ps.setObject(i++, null);
				ps.setObject(i++, null);
				ps.setObject(i++, null);
				ps.setObject(i++, jsonArray.getJSONObject(j).get("startTime"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("stopTime"));

				ps.setObject(i++, jsonArray.getJSONObject(j).get("routeCode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("runCode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("schedulecode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("routeName"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("scheduleForRouteCode"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("busNo"));
				ps.setObject(i++, null);
				ps.setObject(i++, null);
				ps.setObject(i++, null);
				ps.setObject(i++, null);
				ps.setObject(i++, jsonArray.getJSONObject(j).get("startTime"));
				ps.setObject(i++, jsonArray.getJSONObject(j).get("stopTime"));
				ps.addBatch();
			}
			ps.executeBatch();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void storeStopsOnRoute(List<JSONObject> jsonObject) {
		String insertQuery = "INSERT INTO source_crawler.t_brts_route_stops (parent_id,root_id,city,bus_schedule_id,schedule_for_route_code, bus_stop_code, bus_arrival_time, bus_departure_time, bus_stop_sequence, bus_stop_name, bus_routeid, bus_stop_longitude, bus_stop_latitude) "
				+ "values (0,0,'ahmedabad',?,?,?,?,?,?,?,?,?,?) "
				+ "ON DUPLICATE KEY UPDATE parent_id=0, root_id=0,city='ahmedabad', bus_schedule_id=?, schedule_for_route_code=?, bus_stop_code=?, bus_arrival_time=?, bus_departure_time=?, bus_stop_sequence=?, bus_stop_name=?, bus_routeid=?, bus_stop_longitude=?, bus_stop_latitude=?";

		try (Connection con = DatabaseUtility.getLocalConnection()) {
			PreparedStatement ps = con.prepareStatement(insertQuery);
			for (JSONObject js : jsonObject) {
				int i = 1;
				ps.setObject(i++, js.get("scheduleId"));
				ps.setObject(i++, js.get("scheduleForRouteCode"));
				ps.setObject(i++, js.get("stopCode"));
				ps.setObject(i++, js.get("arrivalTime"));
				ps.setObject(i++, js.get("departureTime"));
				ps.setObject(i++, js.get("sequenceNumber"));
				ps.setObject(i++, js.get("stopName"));
				ps.setObject(i++, js.get("routeCode"));
				ps.setObject(i++, js.getJSONObject("position").get("stopLongitude"));
				ps.setObject(i++, js.getJSONObject("position").get("stopLatitude"));
				ps.setObject(i++, js.get("scheduleId"));
				ps.setObject(i++, js.get("scheduleForRouteCode"));
				ps.setObject(i++, js.get("stopCode"));
				ps.setObject(i++, js.get("arrivalTime"));
				ps.setObject(i++, js.get("departureTime"));
				ps.setObject(i++, js.get("sequenceNumber"));
				ps.setObject(i++, js.get("stopName"));
				ps.setObject(i++, js.get("routeCode"));
				ps.setObject(i++, js.getJSONObject("position").get("stopLongitude"));
				ps.setObject(i++, js.getJSONObject("position").get("stopLatitude"));
				ps.addBatch();
			}
			ps.executeBatch();

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public void updateFinishStatus(RouteInfo route) {
		String updateQuery = "UPDATE source_crawler.d_brts_route_data SET last_extraction_status='F' WHERE id= ?" ;
		try(Connection con = DatabaseUtility.getLocalConnection()) {
			PreparedStatement ps = con.prepareStatement(updateQuery);
			ps.setInt(1, route.id());
			ps.execute();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public List<RouteInfo> getAllRouteIdFromDB() {
		String query = "SELECT id, bus_route_code FROM source_crawler.d_brts_route_data WHERE last_extraction_status='P' " ;
		List<RouteInfo> routeIds = new ArrayList<>();
		try(Connection con = DatabaseUtility.getLocalConnection()) {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, "P");
			try(ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					routeIds.add(new RouteInfo(rs.getInt(1), rs.getString(2)));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return routeIds;
	}
	
	
	public List<BusScheduleCode> getAllScheduleCode() {
		String query = "SELECT id, schedule_for_route_code FROM source_crawler.d_brts_busesonroute_data WHERE last_extraction_status=?" ;
		List<BusScheduleCode> scheduleCode = new ArrayList<>();
		try(Connection con = DatabaseUtility.getLocalConnection()) {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, "P");
			try(ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					scheduleCode.add(new BusScheduleCode(rs.getInt(1), rs.getString(2)));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return scheduleCode;
	}
	
	public void updateScheduleCodeTableStatus(BusScheduleCode code) {
		String updateQuery = "UPDATE source_crawler.d_brts_busesonroute_data SET last_extraction_status='F' WHERE id= ?" ;
		try(Connection con = DatabaseUtility.getLocalConnection()) {
			PreparedStatement ps = con.prepareStatement(updateQuery);
			ps.setInt(1, code.id());
			ps.execute();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	

}
