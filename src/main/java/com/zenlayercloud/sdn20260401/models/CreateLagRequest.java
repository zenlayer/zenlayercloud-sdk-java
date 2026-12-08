package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class CreateLagRequest extends TeaModel {


    /**
     * 作为 LAG 首个成员的数据中心端口 ID。
     * 端口须处于 RUNNING 状态、未加入其他 LAG，且其上没有业务。
     * 可通过 **DescribeLagAvailablePorts** 接口（不传 `lagId`）获取。
     */
    public String portId;

    /**
     * LAG 名称。
     */
    public String lagName;

    public String getPortId() {
        return this.portId;
    }

    public void setPortId(String portId) {
        this.portId = portId;
    }

    public String getLagName() {
        return this.lagName;
    }

    public void setLagName(String lagName) {
        this.lagName = lagName;
    }

}