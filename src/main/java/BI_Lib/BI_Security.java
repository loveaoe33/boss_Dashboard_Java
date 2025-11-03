package BI_Lib;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

public class BI_Security {
	
	private List address_List =new ArrayList<>();

	public BI_Security() {
		add_Address();
	}
	
	private String get_Address(HttpServletRequest request) {
	    // 優先讀取真實客戶端 IP（由 Nginx 傳遞）
	    String ip = request.getHeader("X-Forwarded-For");
	    if (ip != null && ip.contains(",")) {
	        // 如果有多層代理，只取第一個 IP
	        ip = ip.split(",")[0].trim();
	    }

	    // 若沒有 X-Forwarded-For，就嘗試讀 X-Real-IP
	    if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
	        ip = request.getHeader("X-Real-IP");
	    }

	    // 若仍抓不到，才使用 request.getRemoteAddr()
	    if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
	        ip = request.getRemoteAddr();
	    }
	    System.out.print("ip位置:"+ip);
		return ip;
	}
	
	private void add_Address() {
		address_List.add("192.168.2.171");
		address_List.add("192.168.2.244");
		address_List.add("0:0:0:0:0:0:0:1");
	}
	
	public boolean check_Adress(HttpServletRequest request) {
	   boolean address_Check=address_List.stream().anyMatch(s->s.equals(get_Address(request)));
	   return address_Check;
				
	}
	
	
	public String get_Adress(HttpServletRequest request) {
	    String ip = request.getHeader("X-Forwarded-For");

	    // 若沒有 X-Forwarded-For，就嘗試讀 X-Real-IP
	    if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
	        ip = request.getHeader("X-Real-IP");
	    }		
	    return ip;
					
		}
	
	
	
	
	
}
