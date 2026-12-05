package vn.com.vang.db;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import vn.com.unit.miragesql.miragesql.SqlManager;
import vn.com.unit.miragesql.miragesql.SqlManagerImpl;
import vn.com.unit.miragesql.miragesql.dialect.PostgreSQLDialect;
import vn.com.unit.miragesql.miragesql.integration.spring.SpringConnectionProvider;

import javax.sql.DataSource;

@AutoConfiguration(before = DataSourceAutoConfiguration.class)
@ConditionalOnClass(SqlManager.class)
@EnableConfigurationProperties(DataSourceProperties.class)
public class MirageAutoConfiguration {

    @Bean
    public DataSource dataSource(DataSourceProperties props) {
        DataSourceBuilder<?> ds = DataSourceBuilder.create();
        ds.url(props.getUrl());
        ds.username(props.getUsername());
        ds.password(props.getPassword());
        ds.driverClassName(props.getDriver());
        return ds.build();
    }

    @Bean
    public DataSourceTransactionManager transactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean
    public SpringConnectionProvider connectionProvider(DataSourceTransactionManager transactionManager) {
        SpringConnectionProvider provider = new SpringConnectionProvider();
        provider.setTransactionManager(transactionManager);
        return provider;
    }

    @Bean
    public PostgreSQLDialect dialect() {
        return new PostgreSQLDialect();
    }

    @Bean
    public SqlManager sqlManager(SpringConnectionProvider connectionProvider, PostgreSQLDialect dialect) {
        SqlManagerImpl sqlManager = new SqlManagerImpl();
        sqlManager.setConnectionProvider(connectionProvider);
        sqlManager.setDialect(dialect);
        return sqlManager;
    }
}