package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeLagAvailablePortsRequest extends TeaModel {


    /**
     * LAG ID。
     * 传入时返回可加入该 LAG 的数据中心端口；不传时返回可用于创建 LAG 的数据中心端口。
     */
    public String lagId;

    public String getLagId() {
        return this.lagId;
    }

    public void setLagId(String lagId) {
        this.lagId = lagId;
    }

}