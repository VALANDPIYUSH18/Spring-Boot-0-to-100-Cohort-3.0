package com.pv.week1Intoduction.IntoductionsToSpringBoot;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IntodutionsToSpringBootApplication  implements CommandLineRunner {
    Apple obj;

    @Override
    public void run(String... args) throws Exception
    {
       

    }

    public static void main(String[] args)
    {
        SpringApplication.run(IntodutionsToSpringBootApplication.class, args);

	}


}


