package org.kgc.easybug.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class easybuyOrder {
    private int eo_id;
    private String eo_user_id;
    private String eo_user_name;
    private String eo_user_address;
    private BigDecimal eo_cost;
    private int eo_status;
    private Date eo_create_time;
}
