package BI_Lib;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import com.fasterxml.jackson.databind.ObjectMapper;

import BI_Object.AccountData;

public class BI_HttpMethod {
	private ObjectMapper mapper;

	public BI_HttpMethod() {

	}

	private String getMethnd(String jsonData,String url) {
		try {

		} catch (Exception e) {
		}

		return "S";

	}

	private String postMethod(String jsonData,String urlApi) {

		try {
			// 要發送的後端 API
			URL url = new URL(urlApi);
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();

			// 設定為 POST
			conn.setRequestMethod("POST");
			conn.setDoOutput(true);
			conn.setReadTimeout(5000);
            conn.setConnectTimeout(5000);
			// 設定標頭
			conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

			// 要送的資料(JSON 格式)
//			String jsonInputString = "{\"username\":\"admin\", \"password\":\"1234\"}";

			// 寫出資料
			try (OutputStream os = conn.getOutputStream()) {
				byte[] input = jsonData.getBytes("utf-8");
				os.write(input, 0, input.length);
			}

			// 讀取回應
			int status = conn.getResponseCode();
			System.out.println("Response Code: " + status);
			StringBuilder response = new StringBuilder();
			String responseLine;
			try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"))) {
				while ((responseLine = br.readLine()) != null) {
					response.append(responseLine.trim());
				}

				System.out.println("Response: " + response.toString());
			}
			conn.disconnect();
			return response.toString();

		} catch (Exception e) {
			e.printStackTrace();
			return "connec fail";

		}
	}

	public String methodCase(String jsonData, String method,String urlApi) {

		if (method.equals("get")) {

		} else if (method.equals("post")) {
			return postMethod(jsonData,urlApi);
		} else {

		}

		return "S";
	}

}
