package org.kgc.easybug.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class easybuyComment {
    private int ec_id;
    private String ec_reply;
    private String ec_content;
    private Date ec_create_time;
    private Date ec_reply_time;
    private String ec_nick_name;
}
