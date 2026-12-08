package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 描述 LAG 成员端口的流量占比。
 */
public class LagMemberTrafficRatio extends TeaModel {


    /**
     * 成员端口 ID。
     */
    public String portId;

    /**
     * 成员端口名称。
     */
    public String portName;

    /**
     * 入方向流量占 LAG 总流量的百分比。
     * 按查询时间段内的平均流量计算，保留 1 位小数。
     */
    public Double inPercentage;

    /**
     * 出方向流量占 LAG 总流量的百分比。
     * 按查询时间段内的平均流量计算，保留 1 位小数。
     */
    public Double outPercentage;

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

    public Double getInPercentage() {
        return this.inPercentage;
    }

    public void setInPercentage(Double inPercentage) {
        this.inPercentage = inPercentage;
    }

    public Double getOutPercentage() {
        return this.outPercentage;
    }

    public void setOutPercentage(Double outPercentage) {
        this.outPercentage = outPercentage;
    }

}