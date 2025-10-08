
package com.vmc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class ServiceRegistryMain {

	public static void main(String[] args) {
		SpringApplication.run(ServiceRegistryMain.class, args);
	}

}
