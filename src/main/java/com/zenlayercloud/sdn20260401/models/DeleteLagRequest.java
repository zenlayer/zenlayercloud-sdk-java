package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DeleteLagRequest extends TeaModel {


    /**
     * LAG ID。
     */
    public String lagId;

    public String getLagId() {
        return this.lagId;
    }

    public void setLagId(String lagId) {
        this.lagId = lagId;
    }

}