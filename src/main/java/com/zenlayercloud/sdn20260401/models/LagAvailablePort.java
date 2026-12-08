package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 描述可加入 LAG 的数据中心端口。
 */
public class LagAvailablePort extends TeaModel {


    /**
     * 数据中心端口 ID。
     */
    public String portId;

    /**
     * 数据中心端口名称。
     */
    public String portName;

    /**
     * 数据中心端口规格。
     */
    public String portType;

    /**
     * 数据中心端口物理状态。
     */
    public String physicalStatus;

    /**
     * 城市名称。
     */
    public String cityName;

    public String getPortId() {
        return this.portId;
    }

    public void setPortId(String portId) {
        this.portId = portId;
    }

    public String getPortName() {
        return this.portName;
    }

    public void setPortName(String portName) {
        this.portName = portName;
    }

    public String getPortType() {
        return this.portType;
    }

    public void setPortType(String portType) {
        this.portType = portType;
    }

    public String getPhysicalStatus() {
        return this.physicalStatus;
    }

    public void setPhysicalStatus(String physicalStatus) {
        this.physicalStatus = physicalStatus;
    }

    public String getCityName() {
        return this.cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

}