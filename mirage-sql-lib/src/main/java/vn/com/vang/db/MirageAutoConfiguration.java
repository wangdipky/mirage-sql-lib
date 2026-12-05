package vn.com.vang.db;

import javax.sql.DataSource;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import vn.com.unit.miragesql.miragesql.SqlManager;
import vn.com.unit.miragesql.miragesql.SqlManagerImpl;
import vn.com.unit.miragesql.miragesql.dialect.PostgreSQLDialect;
import vn.com.unit.miragesql.miragesql.integration.spring.SpringConnectionProvider;
import vn.com.vang.bean.SqlExecuterBean;

@AutoConfiguration(afterName = {
        "org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration",
        "org.springframework.boot.jdbc.autoconfigure.DataSourceTransactionManagerAutoConfiguration",
        "org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration"
})
@AutoConfigureOrder(Ordered.LOWEST_PRECEDENCE)
@ConditionalOnClass(SqlManager.class)
@ConditionalOnProperty(prefix = "mirage", name = "enabled", havingValue = "true", matchIfMissing = true)
public class MirageAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public SpringConnectionProvider connectionProvider(DataSource dataSource) {
        SpringConnectionProvider provider = new SpringConnectionProvider();
        provider.setTransactionManager(new DataSourceTransactionManager(dataSource));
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

    @Bean
    @ConditionalOnMissingBean
    public SqlExecuterBean sqlExecuterBean(SqlManager sqlManager) {
        return new SqlExecuterBean(sqlManager);
    }
}