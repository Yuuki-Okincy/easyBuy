package org.kgc.easybug.Dao.Category.Impl;

import org.kgc.easybug.Dao.BaseDao;
import org.kgc.easybug.Dao.Category.EditCategory;

public class EditCategoryImpl extends BaseDao implements EditCategory {

    //检查类别名称是否已经存在，存在则返回true，不存在返回false
    @Override
    public boolean checkCategoryExists(String epc_name) {
        try{
            getConn();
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
        } finally {
            closeAll();
        }
    }

    @Override
    public int addCategory(int epc_parent_id, String epc_name) {
        try{
            if (checkCategoryExists(epc_name)){
                // 同名分类已存在，避免重复插入
                return 0;
            }
            // 不存在同名分类时才插入新分类
            getConn();
            String sql = "insert into easybuy_product_category (epc_name,epc_parent_id) values (?, ?)";
            ps=conn.prepareStatement(sql);
            ps.setString(1, epc_name);
            ps.setInt(2, epc_parent_id);
            return ps.executeUpdate();
        }catch (Exception e){
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }

    @Override
    public int deleteCategory(int epc_id) {
        String sql = "delete from easybuy_product_category where epc_id = ? ";
        try{
            getConn();
            ps=conn.prepareStatement(sql);
            ps.setInt(1, epc_id);
            return ps.executeUpdate();
        }catch (Exception e){
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }
}