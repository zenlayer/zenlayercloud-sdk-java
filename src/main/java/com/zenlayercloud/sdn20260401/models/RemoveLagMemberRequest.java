package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class RemoveLagMemberRequest extends TeaModel {


    /**
     * LAG ID。
     */
    public String lagId;

    /**
     * 要移除的成员端口 ID。
     */
    public String portId;

    public String getLagId() {
        return this.lagId;
    }

    public void setLagId(String lagId) {
        this.lagId = lagId;
    }

    public String getPortId() {
        return this.portId;
    }

    public void setPortId(String portId) {
        this.portId = portId;
    }

}