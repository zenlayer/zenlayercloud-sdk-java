package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class ModifyLagAttributeRequest extends TeaModel {


    /**
     * LAG ID。
     */
    public String lagId;

    /**
     * LAG 名称。
     */
    public String lagName;

    public String getLagId() {
        return this.lagId;
    }

    public void setLagId(String lagId) {
        this.lagId = lagId;
    }

    public String getLagName() {
        return this.lagName;
    }

    public void setLagName(String lagName) {
        this.lagName = lagName;
    }

}