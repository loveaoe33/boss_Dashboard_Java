package BI_Lib;

import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

public class BI_Security {
	
	private List address_List =new ArrayList<>();

	public BI_Security() {
		add_Address();
	}
	
	public String get_Address(HttpServletRequest request) {
	    String ip = null;

	    // 優先讀取真實客戶端 IP（由 Nginx 傳遞）
	    ip = request.getHeader("X-Forwarded-For");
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
		return ip;
	}
	
	public void add_Address() {
		address_List.add("192.168.2.171");
		address_List.add("192.168.2.244");
	}
	
	public boolean check_Adress(String address) {
	   boolean address_Check=address_List.stream().anyMatch(s->s.equals(address));
	   return address_Check;
				
	}
	
	
	
	
	
}
