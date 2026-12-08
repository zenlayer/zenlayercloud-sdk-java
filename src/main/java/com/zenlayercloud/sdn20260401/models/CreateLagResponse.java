package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class CreateLagResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * LAG ID。
     */
    public String lagId;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getLagId() {
        return this.lagId;
    }

    public void setLagId(String lagId) {
        this.lagId = lagId;
    }

}