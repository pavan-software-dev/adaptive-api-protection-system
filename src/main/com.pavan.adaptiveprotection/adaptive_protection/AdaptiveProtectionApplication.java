//package adaptive_protection;
//
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//@SpringBootApplication
//public class AdaptiveProtectionApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(AdaptiveProtectionApplication.class, args);
//	}
//
//}
package adaptive_protection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
		"adaptive_protection",
		"com.pavan.adaptiveprotection"
})
public class AdaptiveProtectionApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdaptiveProtectionApplication.class, args);
	}

}
