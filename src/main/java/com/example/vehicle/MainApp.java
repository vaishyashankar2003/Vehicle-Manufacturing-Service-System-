package com.example.vehicle;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

	public static void main(String[] args) {
		 ApplicationContext context = new ClassPathXmlApplicationContext("SpringConfig.xml");
          ServiceCenter svc = context.getBean("serviceCenter",ServiceCenter.class);
          svc.performService();
	}

}
/**=== Vehicle Manufacturing & Service System ===
Engine Details: Type = Diesel, HorsePower = 180
Tyre Details: Brand = MRF, Size = 18
Vehicle: Toyota Fortuner
Service Type: Full Engine Checkup
**/
