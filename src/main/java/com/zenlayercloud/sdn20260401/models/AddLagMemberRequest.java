package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class AddLagMemberRequest extends TeaModel {


    /**
     * LAG ID。
     */
    public String lagId;

    /**
     * 要加入 LAG 的数据中心端口 ID。
     * 端口须与 LAG 位于同一数据中心，端口规格和端口类别与 LAG 一致，处于 RUNNING 状态、未加入其他 LAG，且其上没有业务。
     * 可通过 **DescribeLagAvailablePorts** 接口（传入 `lagId`）获取。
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