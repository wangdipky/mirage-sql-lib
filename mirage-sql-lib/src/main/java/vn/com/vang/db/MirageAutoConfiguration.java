package vn.com.vang.db;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.jdbc.autoconfigure.DataSourceTransactionManagerAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import vn.com.unit.miragesql.miragesql.SqlManager;
import vn.com.unit.miragesql.miragesql.SqlManagerImpl;
import vn.com.unit.miragesql.miragesql.dialect.PostgreSQLDialect;
import vn.com.unit.miragesql.miragesql.integration.spring.SpringConnectionProvider;

import javax.sql.DataSource;

@AutoConfiguration(after = {
        DataSourceAutoConfiguration.class,
        HibernateJpaAutoConfiguration.class,
        DataSourceTransactionManagerAutoConfiguration.class
})
@ConditionalOnClass({SqlManager.class})
@ConditionalOnBean({ DataSource.class, PlatformTransactionManager.class })
@EnableConfigurationProperties(DataSourceProperties.class)
@ComponentScan("vn.com.vang.bean")
public class MirageAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public DataSource dataSource(DataSourceProperties props) {
        DataSourceBuilder<?> ds = DataSourceBuilder.create();
        ds.url(props.getUrl());
        ds.username(props.getUsername());
        ds.password(props.getPassword());
        ds.driverClassName(props.getDriver());
        return ds.build();
    }

    @Bean
    @ConditionalOnMissingBean
    public DataSourceTransactionManager transactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean
    @ConditionalOnMissingBean
    public SpringConnectionProvider connectionProvider(DataSourceTransactionManager transactionManager) {
        SpringConnectionProvider provider = new SpringConnectionProvider();
        provider.setTransactionManager(transactionManager);
        return provider;
    }

    @Bean
    @ConditionalOnMissingBean
    public PostgreSQLDialect dialect() {
        return new PostgreSQLDialect();
    }

    @Bean
    @ConditionalOnMissingBean
    public SqlManager sqlManager(SpringConnectionProvider connectionProvider, PostgreSQLDialect dialect) {
        SqlManagerImpl sqlManager = new SqlManagerImpl();
        sqlManager.setConnectionProvider(connectionProvider);
        sqlManager.setDialect(dialect);
        return sqlManager;
    }
}