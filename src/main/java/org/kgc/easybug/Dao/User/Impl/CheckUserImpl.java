package org.kgc.easybug.Dao.User.Impl;

import org.kgc.easybug.Dao.BaseDao;
import org.kgc.easybug.Dao.User.CheckUser;

public class CheckUserImpl extends BaseDao implements CheckUser {
    @Override
    public boolean checkUserExist(String username) {
        try{
            getConn();
            String sql = "select * from easybuy_user where eu_user_name=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            //如果查找到则返回true，否则返回false
            if (rs.next()){
                return true;
            }else {
                return false;
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }

    @Override
    public boolean checkUserLogin(String username, String password) {
        try{
            getConn();
            String sql = "select * from easybuy_user where eu_user_name=? and eu_password=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();
            //如果查找到则返回true，否则返回false
            if (rs.next()){
                return true;
            }else {
                return false;
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }

    @Override
    public int judgeUserOrRoot(String username) {
        try{
            getConn();
            String sql = "select eu_status from easybuy_user where eu_user_name=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            //如果查找到则返回true，否则返回false
            if (rs.next()){
                if (rs.getInt("eu_status") == 2){
                    return 2;
                }else if (rs.getInt("eu_status") == 1){
                    return 1;
                }
            }else {
                return 0;
            }
            return 0;
        }catch (Exception e){
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }
}
