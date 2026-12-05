package vn.com.vang.db;

import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("spring.datasource")
@Getter
public class DataSourceProperties {

    private String url;
    private String username;
    private String password;
    private String driver;
}