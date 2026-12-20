package org.kgc.easybug.Dao.User.Impl;

import org.kgc.easybug.Dao.BaseDao;
import org.kgc.easybug.Dao.User.User;
import org.kgc.easybug.Entity.easybuyUser;

public class UserImpl extends BaseDao implements User {
    @Override
    public int registerUser(easybuyUser user) {
        try{
            String sql = "insert into easybuy_user values(default,?,?,?,?,?,?,?,?,?)";
            return executeUpdate(sql,
                    user.getEu_user_name(),
                    user.getEu_password(),
                    user.getEu_sex(),
                    user.getEu_birthday_code(),
                    user.getEu_email(),
                    user.getEu_mobile(),
                    user.getEu_address(),
                    user.getEu_status(),
                    user.getEu_create_time()
            );
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    //登录
    @Override
    public int login(easybuyUser user) {
        try{
            String sql = "select eu_password,eu_user_name from easybuy_user where eu_user_name = ? and eu_password = ?";
            ps = conn.prepareStatement(sql);

            ps.setString(1, user.getEu_user_name());
            ps.setString(2, user.getEu_password());

            rs = ps.executeQuery();
            if (rs.next()){
                if (rs.getString("eu_password").equals(user.getEu_password()) && rs.getString("eu_user_name").equals(user.getEu_user_name()))
                System.out.println("登录成功");
                return 1;
            }else {
                System.out.println("登录失败");
                return 0;
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

}
