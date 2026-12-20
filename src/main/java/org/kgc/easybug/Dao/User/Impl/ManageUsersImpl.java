package org.kgc.easybug.Dao.User.Impl;

import org.kgc.easybug.Dao.BaseDao;
import org.kgc.easybug.Dao.User.ManageUsers;
import org.kgc.easybug.Entity.easybuyUser;

public class ManageUsersImpl extends BaseDao implements ManageUsers {
    @Override
    public int updateUser(easybuyUser user) {
        try{
            getConn();
            String sql = "update easybuy_user set eu_user_name=?, eu_password=?, eu_sex=?, eu_birthday_code=?, eu_email=?, eu_mobile=?, eu_address=?, eu_status=? where eu_user_id=?";
            ps=conn.prepareStatement(sql);
            ps.setString(1, user.getEu_user_name());
            ps.setString(2, user.getEu_password());
            ps.setString(3, String.valueOf(user.getEu_sex()));
            if (user.getEu_birthday_code() != null) {
                ps.setDate(4, new java.sql.Date(user.getEu_birthday_code().getTime()));
            } else {
                ps.setNull(4, java.sql.Types.DATE);
            }
            ps.setString(5, user.getEu_email());
            ps.setString(6, user.getEu_mobile());
            ps.setString(7, user.getEu_address());
            ps.setInt(8, user.getEu_status());
            ps.setString(9, user.getEu_user_id());
            return ps.executeUpdate();
        }catch (Exception e){
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }

    @Override
    public int deleteUser(int id) {
        try{
            getConn();
            String sql = "delete from easybuy_user where eu_user_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, String.valueOf(id));
            return ps.executeUpdate();
        }catch (Exception e){
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }
}
