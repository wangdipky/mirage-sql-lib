package vn.com.vang.bean;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import vn.com.unit.miragesql.miragesql.ClasspathSqlResource;
import vn.com.unit.miragesql.miragesql.SqlManager;
import vn.com.vang.common.SqlFileUtils;

import java.util.List;

/**
 * class: SqlExecuterBean
 * author: QuangDK
 */
@Component
@RequiredArgsConstructor
@Transactional
@ConditionalOnBean(SqlManager.class)
public class SqlExecuterBean {

    private final SqlManager sqlManager;

    public <T> List<T> getResultList(Class<?> mirage, String query, Class<T> response) {

        ClasspathSqlResource sqlRs = SqlFileUtils.buildSqlRs(mirage, query);
        return sqlManager.getResultList(response, sqlRs);
    }

    public <T> List<T> getResultList(Class<?> mirage, String query, Class<T> response, Object param) {

        ClasspathSqlResource sqlRs = SqlFileUtils.buildSqlRs(mirage, query);
        return sqlManager.getResultList(response, sqlRs, param);
    }

    public <T> T getSigleResult(Class<?> mirage, String query, Class<T> response) {

        ClasspathSqlResource sqlRs = SqlFileUtils.buildSqlRs(mirage, query);
        return sqlManager.getSingleResult(response, sqlRs);
    }

    public <T> T getSigleResult(Class<?> mirage, String query, Class<T> response, Object param) {

        ClasspathSqlResource sqlRs = SqlFileUtils.buildSqlRs(mirage, query);
        return sqlManager.getSingleResult(response, sqlRs, param);
    }

    public Integer executeUpdate(Class<?> mirage, String query, Object param) {

        ClasspathSqlResource sqlRs = SqlFileUtils.buildSqlRs(mirage, query);
        return sqlManager.executeUpdate(sqlRs, param);
    }
}