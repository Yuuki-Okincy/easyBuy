package org.kgc.easybug.Dao.GoodsInfoManage.Impl;

import org.kgc.easybug.Dao.BaseDao;
import org.kgc.easybug.Dao.GoodsInfoManage.UpdateGoods;
import org.kgc.easybug.Entity.easybuyProduct;

public class UpdateGoodsImpl extends BaseDao implements UpdateGoods {

    @Override
    public int updateGoods(easybuyProduct easybuy_product) {
        try{
            getConn();
            String sql = "update easybuy_product set " +
                    "ep_name = ?," +
                    " ep_description = ?," +
                    " ep_price = ?," +
                    " ep_stock = ?," +
                    " epc_id = ?," +
                    " epc_child_id = ?," +
                    " ep_file_name = ?" +
                    " where ep_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, easybuy_product.getEp_name());
            ps.setString(2, easybuy_product.getEp_description());
            ps.setBigDecimal(3, easybuy_product.getEp_price());
            ps.setInt(4, easybuy_product.getEp_stock());
            ps.setInt(5, easybuy_product.getEpc_id());
            ps.setInt(6, easybuy_product.getEpc_child_id());
            ps.setString(7, easybuy_product.getEp_file_name());
            ps.setInt(8, easybuy_product.getEp_id());
            return ps.executeUpdate();
        }catch (Exception e){
            throw new RuntimeException(e);
        } finally {
            closeAll();
        }
    }
}
