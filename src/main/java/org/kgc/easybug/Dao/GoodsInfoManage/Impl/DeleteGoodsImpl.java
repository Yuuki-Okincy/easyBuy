package org.kgc.easybug.Dao.GoodsInfoManage.Impl;

import org.kgc.easybug.Dao.BaseDao;
import org.kgc.easybug.Dao.GoodsInfoManage.DeleteGoods;

public class DeleteGoodsImpl extends BaseDao implements DeleteGoods {
    //删除商品接口实现
    @Override
    public int deleteGoods(int id) {
        try{
            getConn();
            String sql = "delete from easybuy_product where ep_id = ?";
            ps=conn.prepareStatement(sql);
            ps.setInt(1,id);
            return ps.executeUpdate();
        }catch (Exception e){
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }
}
