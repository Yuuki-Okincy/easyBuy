package org.kgc.easybug.Dao.Category.Impl;

import org.kgc.easybug.Dao.BaseDao;
import org.kgc.easybug.Dao.Category.EditCategory;
import org.kgc.easybug.Entity.easybuyProductCategory;

public class EditCategoryImpl extends BaseDao implements EditCategory {



    //检查类别名称是否已经存在，存在则返回true，不存在返回false
    @Override
    public boolean checkCategoryExists(String epc_name) {
        try{
            String sql = "select 1 from easybuy_product_category where epc_name=? ";
            ps=conn.prepareStatement(sql);
            ps.setString(1, epc_name);
            rs=ps.executeQuery();
            if(rs.next()){
                return true;
            }
            return false;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }


    @Override
    public int addCategory(int epc_parent_id, String epc_name) {
        try{
            if (checkCategoryExists(epc_name)){
                //存在相同的类别名称就设置父分类为0,然后进行添加进数据库
                String sql = "insert into easybuy_product_category (epc_name,epc_parent_id) values (?, ?)";
                ps=conn.prepareStatement(sql);
                ps.setString(1, epc_name);
                ps.setInt(2, epc_parent_id);
                ps.executeUpdate();
                return 1;
            }
            //没有相同的名称就可以进行添加
            String sql = "update easybuy_product_category set epc_parent_id = 0 where epc_name = ? ";
            ps=conn.prepareStatement(sql);
            ps.setString(1, epc_name);
            ps.executeUpdate();
            return 1;

        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public int deleteCategory(int epc_id) {
        String sql = "delete from easybuy_product_category where epc_id = ? ";
        try{
            ps=conn.prepareStatement(sql);
            ps.setInt(1, epc_id);
            return ps.executeUpdate();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
