package BI_Lib;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import jakarta.servlet.http.HttpServletRequest;

public class BI_Security {

	private List address_List = new ArrayList<>();
	private static final int SALT_BYTES=16;  // salt 長度 (bytes)
	private static final int HASH_BYTES=32;  // 產生的 hash 長度 (bytes, 32 => 256 bits)
	private static final int ITERATIONS=100_000; // 迭代次數
	
	private static final String ALGORITHM="PBKDF2WithHmacSHA256";
	private static final SecureRandom RANDOM=new SecureRandom();

	public BI_Security() {
		add_Address();
	}
	
	private static byte[] pbkdf2(char[] password, byte[] salt, int iterations, int keyLength)
	        throws Exception {
	    PBEKeySpec spec = new PBEKeySpec(password, salt, iterations, keyLength);
	    SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
	    return skf.generateSecret(spec).getEncoded();
	}
	
	
	public static String hashPassword(String password) throws Exception{
		byte[] salt =new byte[SALT_BYTES];
		RANDOM.nextBytes(salt);
        byte[] hash = pbkdf2(password.toCharArray(), salt, ITERATIONS, HASH_BYTES * 8);
		String saltB64=Base64.getEncoder().encodeToString(salt);
		String hashB64=Base64.getEncoder().encodeToString(hash);
		return ITERATIONS +":"+saltB64+":"+hashB64;
	}
	
	public static boolean verifyPassword(String password,String stored) throws Exception{
		String [] parts=stored.split(":");
		int iterations=Integer.parseInt(parts[0]);
		byte[] salt=Base64.getDecoder().decode(parts[1]);
		byte[] storedHash=Base64.getDecoder().decode(parts[2]);
		byte[] computedHash= pbkdf2(password.toCharArray(), salt, iterations, storedHash.length * 8);
		return constantTimeEquals(storedHash, computedHash);
		
		
	}
	
	
    private static boolean constantTimeEquals(byte[] a, byte[] b) {
        if (a.length != b.length) return false;
        int diff = 0;
        for (int i = 0; i < a.length; i++) diff |= a[i] ^ b[i];
        return diff == 0;
    }

	
	
	private String get_Address(HttpServletRequest request) {
		// 優先讀取真實客戶端 IP（由 Nginx 傳遞）
		String ip = request.getHeader("X-Forwarded-For");
		if (ip != null && ip.contains(",")) {
			// 如果有多層代理，只取第一個 IP
			ip = ip.split(",")[1].trim();
		}

		// 若沒有 X-Forwarded-For，就嘗試讀 X-Real-IP
		if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("X-Real-IP");
		}

		// 若仍抓不到，才使用 request.getRemoteAddr()
		if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getRemoteAddr();
		}
		System.out.print("ip位置:" + ip);
		return ip;
	}
	
	
	
	private boolean accountVerify() {
		
		return false;
	}

	private void add_Address() {
		address_List.add("192.168.2.171");
		address_List.add("192.168.2.244");
		address_List.add("192.168.2.147");
		address_List.add("0:0:0:0:0:0:0:1");
	}

	public boolean check_Adress(HttpServletRequest request) {
		boolean address_Check = address_List.stream().anyMatch(s -> s.equals(get_Address(request)));
		return address_Check;

	}

	public String get_Adress(HttpServletRequest request) {
		String ip = request.getHeader("X-Real-IP");

		return ip;

	}

}
