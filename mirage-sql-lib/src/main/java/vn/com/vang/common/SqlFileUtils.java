package vn.com.vang.common;

import vn.com.unit.miragesql.miragesql.ClasspathSqlResource;

import java.util.Arrays;

/**
 * class: SqlFileUtils
 * author: QuangDK
 */
public class SqlFileUtils {

    public static ClasspathSqlResource buildSqlRs(Class<?> clazz, String queryName) {

        String sqlFile = buildFileSql(clazz, queryName);
        return new ClasspathSqlResource(sqlFile);
    }

    private static String buildFileSql(Class<?> clazz, String queryName) {

        // Check method exist
        boolean isExist = Arrays.stream(clazz.getMethods())
                .anyMatch(e -> e.getName().equals(queryName));
        if(!isExist) {
            throw new RuntimeException("Query is not found");
        }

        return extractFileUrl(clazz) +
                "_" +
                queryName +
                ".sql";
    }

    private static String extractFileUrl(Class<?> clazz) {

        String packageName = clazz.getName();
        return packageName.replace(".", "/");
    }
}