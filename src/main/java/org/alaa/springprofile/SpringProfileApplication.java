package org.alaa.springprofile;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;


@SpringBootApplication
public class SpringProfileApplication {

    private static final Logger log = LoggerFactory.getLogger(SpringProfileApplication.class);

    public static void main(String[] args) {
        System.out.println("Spring Profile Application");
        org.springframework.boot.SpringApplication application = new SpringApplication(SpringProfileApplication.class);
        ApplicationContext context = application.run(args);
        Environment environment = context.getEnvironment();
        String [] profiles = environment.getActiveProfiles();
        for (String profile : profiles) {
            System.out.println("Application Configuration based on profile: " + profile);
        }
        System.out.println("Application server.port = " + environment.getProperty("server.port"));

        DataSource dataSource = context.getBean(DataSource.class);
        try(Connection connection = dataSource.getConnection()){
            DatabaseMetaData metaData = connection.getMetaData();
            System.out.println("Database connection established");
            System.out.println("Connected to database: " + metaData.getDatabaseProductName());
            System.out.println("Database version: " + metaData.getDatabaseProductVersion());
            System.out.println("Database driver: " + metaData.getDriverName());
            System.out.println("Database driver version: " + metaData.getDriverVersion());
            System.out.println("Database URL: " + metaData.getURL());
            System.out.println("Database user: " + metaData.getUserName());
        }catch(Exception e){
            log.error(e.getMessage(), e);
        }
    }

}
