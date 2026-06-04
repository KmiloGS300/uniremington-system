package co.edu.uniremington.msstudents;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsStudentsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsStudentsApplication.class, args);
    }
}