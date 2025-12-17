package com.amdcity.common;

import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;

import com.gargoylesoftware.htmlunit.BrowserVersion;
import com.gargoylesoftware.htmlunit.FormEncodingType;
import com.gargoylesoftware.htmlunit.HttpMethod;
import com.gargoylesoftware.htmlunit.Page;
import com.gargoylesoftware.htmlunit.WebClient;
import com.gargoylesoftware.htmlunit.WebRequest;
import com.gargoylesoftware.htmlunit.WebResponse;
import com.gargoylesoftware.htmlunit.util.NameValuePair;

public class WebClientManager {

	static WebClient webClient;

	public static void initWebClient() {
		webClient = new WebClient(BrowserVersion.CHROME);
		webClient.getOptions().setJavaScriptEnabled(false);
		webClient.getOptions().setCssEnabled(false);
		webClient.getOptions().setUseInsecureSSL(true);
		webClient.getOptions().setThrowExceptionOnFailingStatusCode(false);
		webClient.getOptions().setThrowExceptionOnScriptError(false);
	}

	public String getResponse(String strUrl) throws Exception {

		WebRequest request = new WebRequest(new URL(strUrl), HttpMethod.GET);

		Page page = getPage(request);

		String returnValue = page.getWebResponse().getContentAsString();
		page.cleanUp();
		return returnValue;
	}

	public String getResponseWithParamter(String strUrl, Map<String, Object> params, String token) throws Exception {

		WebRequest request = new WebRequest(new URL(strUrl), HttpMethod.GET);

		request.setCharset(StandardCharsets.UTF_8);
//		request.setEncodingType(FormEncodingType.URL_ENCODED);
		if (token != null) {
			request.setAdditionalHeader("Authorization", "Bearer " + token);
		}
		List<NameValuePair> nvp = new ArrayList<>();
		if (params != null) {
			params.entrySet().stream().filter(entry -> !entry.getKey().startsWith("header.")).forEach(entry -> {
				String key = entry.getKey();
				Object value = entry.getValue();
				nvp.add(new NameValuePair(key, String.valueOf(value)));
			});
		}

		if (!nvp.isEmpty()) {
			request.setRequestParameters(nvp);
		}


		Page page = getPage(request);

		String returnValue = page.getWebResponse().getContentAsString();
		page.cleanUp();
		return returnValue;
	}

	
	public InputStream getResponseAsStream(String strUrl) throws Exception {

		WebRequest request = new WebRequest(new URL(strUrl), HttpMethod.GET);

		Page page = getPage(request);

		InputStream returnValue = page.getWebResponse().getContentAsStream();
		page.cleanUp();
		return returnValue;
	}

	public String getResponseWithParameters(String strUrl, Map<String, Object> params, String referer)
			throws Exception {

		WebRequest request = new WebRequest(new URL(strUrl), HttpMethod.POST);

		if (referer != null) {
			request.setAdditionalHeader("Referer", referer);
		}
		request.setCharset(StandardCharsets.UTF_8);
		request.setEncodingType(FormEncodingType.URL_ENCODED);

		List<NameValuePair> nvp = new ArrayList<>();
		if (params != null) {
			params.entrySet().stream().filter(entry -> !entry.getKey().startsWith("header.")).forEach(entry -> {
				String key = entry.getKey();
				Object value = entry.getValue();
				nvp.add(new NameValuePair(key, String.valueOf(value)));
			});
		}

		if (!nvp.isEmpty()) {
			request.setRequestParameters(nvp);
		}

		Page page = getPage(request);
		String returnValue = page.getWebResponse().getContentAsString();
		page.cleanUp();
		return returnValue;
	}

	public WebResponse getWebResponse(String strUrl, Map<String, Object> params, String referer, String token) throws Exception {

		WebRequest request = new WebRequest(new URL(strUrl), HttpMethod.POST);
		
		if (referer != null) {
			request.setAdditionalHeader("Referer", referer);
		}
		request.setCharset(StandardCharsets.UTF_8);
		request.setAdditionalHeader("Content-Type", "application/x-www-form-urlencoded");

//		request.setEncodingType(FormEncodingType.URL_ENCODED);
		if (token != null) {
			request.setAdditionalHeader("Authorization", "Bearer " + token);
		}
		List<NameValuePair> nvp = new ArrayList<>();
		if (params != null) {
			params.entrySet().stream().filter(entry -> !entry.getKey().startsWith("header.")).forEach(entry -> {
				String key = entry.getKey();
				Object value = entry.getValue();
				nvp.add(new NameValuePair(key, String.valueOf(value)));
			});
		}

		if (!nvp.isEmpty()) {
			request.setRequestParameters(nvp);
		}

		Page page = getPage(request);
		WebResponse returnValue = page.getWebResponse();
		page.cleanUp();
		return returnValue;
	}

	public String getResponse(String strUrl, Map<String, Object> params, String referer, JSONObject requestParamJson)
			throws Exception {

		WebRequest request = new WebRequest(new URL(strUrl), HttpMethod.POST);

		if (referer != null) {
			request.setAdditionalHeader("Referer", referer);
		}
		request.setCharset(StandardCharsets.UTF_8);
		request.setEncodingType(FormEncodingType.URL_ENCODED);

		List<NameValuePair> nvp = new ArrayList<>();
		if (params != null) {
			params.entrySet().stream().filter(entry -> !entry.getKey().startsWith("header.")).forEach(entry -> {
				String key = entry.getKey();
				Object value = entry.getValue();
				nvp.add(new NameValuePair(key, String.valueOf(value)));
			});
		}

		if (!nvp.isEmpty()) {
			request.setRequestParameters(nvp);
		}

		if (requestParamJson != null) {
			request.setRequestBody(requestParamJson.toString());
		}

		Map<String, String> mapHeaders = new LinkedHashMap<>();
		List<String> presetKeys = Arrays.asList("header.Referer");
		if (params != null) {
			params.entrySet().stream()
			.filter(entry -> entry.getKey().startsWith("header.") && !presetKeys.contains(entry.getKey()))
			.forEach(entry -> {
				String key = entry.getKey().substring("header.".length());
				String value = String.valueOf(entry.getValue());
				mapHeaders.put(key, value);
			});
		}

		if (!mapHeaders.isEmpty()) {
			request.setAdditionalHeaders(mapHeaders);
		}

		Page page = getPage(request);
		String returnValue = page.getWebResponse().getContentAsString();
		page.cleanUp();
		return returnValue;
	}
	
	public String getResponse(String strUrl, Map<String, Object> params, String referer, JSONObject requestParamJson, String token)
			throws Exception {

		WebRequest request = new WebRequest(new URL(strUrl), HttpMethod.POST);

		if (referer != null) {
			request.setAdditionalHeader("Referer", referer);
		}
//		request.setCharset(StandardCharsets.UTF_8);
//		request.setEncodingType(FormEncodingType.URL_ENCODED);
		request.setAdditionalHeader("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");

		if (token != null) {
			request.setAdditionalHeader("Authorization", "bearer " + token);
		}


		List<NameValuePair> nvp = new ArrayList<>();
		if (params != null) {
			params.entrySet().stream().filter(entry -> !entry.getKey().startsWith("header.")).forEach(entry -> {
				String key = entry.getKey();
				Object value = entry.getValue();
				nvp.add(new NameValuePair(key, String.valueOf(value)));
			});
		}

		if (!nvp.isEmpty()) {
			request.setRequestParameters(nvp);
		}

		if (requestParamJson != null) {
			request.setRequestBody(requestParamJson.toString());
		}

		Map<String, String> mapHeaders = new LinkedHashMap<>();
		List<String> presetKeys = Arrays.asList("header.Referer");
		if (params != null) {
			params.entrySet().stream()
			.filter(entry -> entry.getKey().startsWith("header.") && !presetKeys.contains(entry.getKey()))
			.forEach(entry -> {
				String key = entry.getKey().substring("header.".length());
				String value = String.valueOf(entry.getValue());
				mapHeaders.put(key, value);
			});
		}

		if (!mapHeaders.isEmpty()) {
			request.setAdditionalHeaders(mapHeaders);
		}

		Page page = getPage(request);
		String returnValue = page.getWebResponse().getContentAsString();
		page.cleanUp();
		return returnValue;
	}


	public Page getPage(WebRequest request) throws Exception {
		return webClient.getPage(request);
	}

//    public String solve(byte[] bytes) {
//        String verifyCode = "";
//        initWebClient();
//        Path tmpFile = null;
//        String captchaKey = "8937ff19de596b04f039bfc569272b43" ;
////        captcha.key=dc18dc7a6eb28468e748bcb7de584168
////        captcha.key=21d8ab70464a19c0fbf6ca5c82f0b057
//        if (captchaKey!=null) {
//         
//            try {
//                tmpFile = Files.createTempFile("captcha_tmp_", ".png");
//                Files.copy(new ByteArrayInputStream(bytes), tmpFile, StandardCopyOption.REPLACE_EXISTING);
//                //Send the first request to the 2captcha
//                String base64Data = Base64.getEncoder().encodeToString(bytes);
//
//                Map<String, Object> params = new HashMap<>();
//                params.put("method", "base64");
//                params.put("key", captchaKey);
//                params.put("body", base64Data);
//
//                String captcha = getResponse("http://2captcha.com/in.php", params, null, null);
//                if (captcha != null) {
//                    String captchaId = captcha.replace("OK|", "");
//
//                    if ("ERROR_ZERO_BALANCE".equals(captchaId)) {
//                        System.out.println("Captcha balance is zero: " + captchaId);
//                        return "";
//                    }
//                    int nCount = 0;
//                    Thread.sleep(5000);
//                    while (nCount < 10) {
//                        captcha = getResponse(String.format("http://2captcha.com/res.php?key=%s&action=get&id=%s", captchaKey, captchaId));
//                        if (captcha.contains("OK|")) {
//                            verifyCode = captcha.replace("OK|", "");
//                            System.out.println("Captcha solved: "+ verifyCode);
//                            break;
//                        } 
//
//                        nCount++;
//                        if (nCount < 10) {
//                            Thread.sleep(5000);
//                        }
//                    }
//                }
//            } catch (Exception e) {
//            	e.printStackTrace();
//            } 
//        }
//		if (tmpFile != null) {
//			try {
//				if (verifyCode != null && !verifyCode.isEmpty()) {
//					Path captchaPath = Paths.get(tmpFile.getParent().toString(), "captcha_1" + ".png");
//					tmpFile.toFile().renameTo(captchaPath.toFile());
//				} else
//					Files.delete(tmpFile);
//			} catch (IOException ex) {
////                LOGGER.error( "Error while deleting captcha file: "+ tmpFile.toAbsolutePath());
//			}
//			
//		}
//		return verifyCode;
//    }

}
