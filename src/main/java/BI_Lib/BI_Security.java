package BI_Lib;

import java.util.ArrayList;
import java.util.List;

public class BI_Security {
	
	private List address_List =new ArrayList<>();

	public BI_Security() {
		add_Address();
	}
	
	public void add_Address() {
		address_List.add("loveaoe33/192.168.2.171");
		address_List.add("192.168.2.243");
	}
	
	public boolean check_Adress(String address) {
	   boolean address_Check=address_List.stream().anyMatch(s->s.equals(address));
	   return address_Check;
				
	}
	
	
	
	
	
}
