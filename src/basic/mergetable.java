package basic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.sql.SQLException;
public class mergetable {

	public static void main(String[] args){
				
	try {	
	read();
	}catch(Exception e) {
		System.out.println(e);
	}
	
	}

	static void read() throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection obj=DriverManager.getConnection("jdbc:mysql://localhost:3306/nav",
					"root","@naveen04m");
		
		Map<String,primaryex> n=new HashMap<>();
		Statement s=obj.createStatement();
		ResultSet rs=s.executeQuery("select mobile,name from primarytable");
		while(rs.next()) {
			//System.out.println(rs.getString(1)+" "+rs.getString(2));
            
			primaryex p=new primaryex();
            p.setMobile(rs.getString("mobile"));
            p.setName(rs.getString("name"));
        
            
//			n.put(rs.getString("mobile"),rs.getString("name"));//
            n.put(p.getMobile(),p);//instead of adding the dirctly we pass the object
            
//          System.out.println(p);
			//System.out.println(n);
		}
		
		List<Person> f=new ArrayList<>();
		
		Statement s2=obj.createStatement();
		ResultSet rs2=s2.executeQuery("select mobile,address from secondarytable");
		while(rs2.next()) {
			
			String m=rs2.getString("mobile");
			if(n.containsKey(m)) {
				primaryex pp=n.get(m);
                //String nn=n.get(m);
						
				Person ppp=new Person();		
				//String aa=rs2.getString("address");
				ppp.setMobile(m);
				ppp.setName(pp.getName());
				ppp.setAddress(rs2.getString("address"));
                f.add(ppp);
                
		//		System.out.println("mobile "+ m+" name "+  nn +" address "+aa);	
       		System.out.println("ppp "+ ppp);	
			}
		}
		obj.close();

	}
}



//list method what ae the method will not support in set
//about compare to method in comparable in string and int
//abut weak hash map
//association,composiation,aggregation
//finalaise
//about colllections and collection


//about servlet
//about the why mapping in eervlet
//about request dispatcher
//about the jsp and servlet

//extention in servlet
//manual mapping and automatic mapping
//types of protocol in servlet
//port and protocol

