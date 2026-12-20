package org.kgc.easybug.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BaseDao {
    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = System.getenv().getOrDefault(
            "EASYBUY_DB_URL",
            "jdbc:mysql://localhost:3306/easybuy?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true");
    public static final String USER = System.getenv().getOrDefault("EASYBUY_DB_USER", "root");
    public static final String PWD = System.getenv().getOrDefault("EASYBUY_DB_PASSWORD", "root");

    //初始化conn
    protected Connection conn = null;
    //初始化ps
    protected PreparedStatement ps = null;
    //初始化rs
    protected ResultSet rs = null;

    //获取连接并返回
    public Connection getConn(){
        try{
            Class.forName(DRIVER);
            conn = DriverManager.getConnection(URL, USER, PWD);
            return conn;
        }catch(Exception e){
            throw new RuntimeException("获取数据库连接失败", e);
        }
    }

    //关闭所有连接
    public void closeAll(){
        if (rs != null){
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                rs = null;
            }
        }
        if (ps != null){
            try {
                ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                ps = null;
            }
        }
        if (conn != null){
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                conn = null;
            }
        }
    }

    //增删改
    public int executeUpdate(String sql,Object... args){
        try {
            //获取连接
            getConn();
            //创建传输器
            ps = conn.prepareStatement(sql);
            //判断是否有参数
            if(args != null && args.length > 0){
                //循环遍历参数列表
                for (int i = 0; i < args.length; i++) {
                    //给ps设置参数
                    ps.setObject(i+1, args[i]);
                }
            }
            //执行传输器，返回执行结果
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("更新失败，原因："+e.getMessage());
            return 0;
        } finally {
            closeAll();
        }
    }
}
