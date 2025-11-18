package BI_Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import BI_Lib.BI_HttpMethod;
import BI_Lib.BI_RangeDate;
import BI_Lib.BI_Security;
import BI_Object.AccountData;
import BI_Object.RequestData;
import BI_Object.RequestData.CompareType;
import BI_Object.date_Condition;
import BI_Object.select_Condition;
import BI_Server.Boss_BiServer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletRequest;

@SpringBootApplication
@RestController
@ComponentScan(basePackages = { "BI_Config", "JPA", "BI_Server", "BI_Object", "BI_Lib" })
public class BI_Data_Controller {

	private Boss_BiServer boss_BiServe;
	private BI_RangeDate bI_RangeDate;
	private ObjectMapper mapper;
	private BI_Security bI_Security;
	private BI_HttpMethod bI_HttpMethod;

	@Autowired
	public BI_Data_Controller(Boss_BiServer boss_BiServe, BI_RangeDate bI_RangeDate, ObjectMapper mapper,
			BI_Security bI_Security, BI_HttpMethod bI_HttpMethod) {
		this.boss_BiServe = boss_BiServe;
		this.bI_RangeDate = bI_RangeDate;
		this.bI_Security = bI_Security;
		this.mapper = mapper;
		this.bI_HttpMethod = bI_HttpMethod;

	}

//	@RequestParam String sqlSelect
	@GetMapping("BI_Data_Controller/cicdTest2") // compareLastMonth
	public String cicdTest2() {
		return "CICDSucesaddddd555ddddddddddsaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaddddddsds";
	}

	@GetMapping("BI_Data_Controller/cicdTest") // compareLastMonth
	public String cicdTest() {
		return "CICDSucesaddddsds";
	}

	@GetMapping("BI_Data_Controller/callCompareLast") // compareLastMonth
	public String callCompareLast(HttpServletRequest request, @RequestParam String sqlSelect)
			throws JsonProcessingException { // ok
		HashMap<String, String> result = new HashMap<>();
		RequestData data = mapper.readValue(sqlSelect, RequestData.class);
		return boss_BiServe.compareCash(data);
	}

	@GetMapping("BI_Data_Controller/callCompareOtherYear") // compareLastMonth
	public String callCompareOtherYear(HttpServletRequest request, @RequestParam String sqlSelect)
			throws JsonProcessingException { // ok
		RequestData requestData = mapper.readValue(sqlSelect, RequestData.class);
		return boss_BiServe.compareCash(requestData);
	}

	@GetMapping("BI_Data_Controller/callRangeAmount")
	public String callRangeAmount(HttpServletRequest request, @RequestParam String sqlSelect)
			throws JsonProcessingException {
		RequestData requestData = mapper.readValue(sqlSelect, RequestData.class);
		return boss_BiServe.compareCash(requestData);
	}

	@ApiResponses({ @ApiResponse(responseCode = "200", description = "發送成功"),
			@ApiResponse(responseCode = "400", description = "參數錯誤") })
	@GetMapping("BI_Data_Controller/initAmountData")
	public String initAmointData(HttpServletRequest request) throws JsonProcessingException { // initData
		RequestData data = RequestData.builder().amountCase(null).chartType(null).compareRadio("initData")
				.compareType(null).build();
		return boss_BiServe.compareCash(data);
	}

	@Operation(summary = "select condition")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "發送成功"),
			@ApiResponse(responseCode = "400", description = "參數錯誤") })
	@GetMapping("BI_Data_Controller/test2")
	public String getSQLSelect(@RequestParam String sqlSelect) throws JsonMappingException, JsonProcessingException {
		return "123";
	}

	@RequestMapping("BI_Data_Controller/getClientInfo")
	public Map<String, String> getClientInfo(HttpServletRequest request) {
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

		Map<String, String> result = new HashMap<>();
		if (bI_Security.check_Adress(request)) {
			result.put("ip true", ip);

		} else {
			result.put("ip false", ip);

		}
		return result;
	}

	@GetMapping("BI_Data_Controller/accountLogin2")
	public String accountLogin() throws Exception {
		String accountJson = "{\"account\":\"Liang01\",\"password\":\"100000:AwNdScPJTn8b6p6nmE+Ykw==:vLhw0JrjWu6hTnJW/uc+XQ0cExaGdcs3cGDbhrmb6wo=\"}";
		AccountData account = mapper.readValue(accountJson, AccountData.class);
		account.password = "100000:AwNdScPJTn8b6p6nmE+Ykw==:vLhw0JrjWu6hTnJW/uc+XQ0cExaGdcs3cGDbhrmb6wo=";
		String result = bI_HttpMethod.methodCase(accountJson, "post", "http://localhost:8091/accountCheck");
//		String hashPassword=bI_Security.hashPassword("chungjen01");	
//		System.out.print("hash後:"+hashPassword);
//		System.out.print("驗證1:"+bI_Security.verifyPassword("chungjen01", hashPassword));
//		System.out.print("驗證2:"+bI_Security.verifyPassword("love30720", hashPassword));
		return result;
	}

}
