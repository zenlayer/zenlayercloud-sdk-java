package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 描述 LAG 成员端口的信息。
 */
public class LagMember extends TeaModel {


    /**
     * 成员端口 ID。
     */
    public String portId;

    /**
     * 成员端口名称。
     */
    public String portName;

    /**
     * 成员端口物理状态。
     */
    public String physicalStatus;

    /**
     * 成员端口在 LAG 中的操作状态。
     */
    public String memberStatus;

    /**
     * 成员端口的 LACP 协商状态。
     */
    public String lacpStatus;

    /**
     * 加入 LAG 的时间。
     */
    public String joinTime;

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

    public String getPhysicalStatus() {
        return this.physicalStatus;
    }

    public void setPhysicalStatus(String physicalStatus) {
        this.physicalStatus = physicalStatus;
    }

    public String getMemberStatus() {
        return this.memberStatus;
    }

    public void setMemberStatus(String memberStatus) {
        this.memberStatus = memberStatus;
    }

    public String getLacpStatus() {
        return this.lacpStatus;
    }

    public void setLacpStatus(String lacpStatus) {
        this.lacpStatus = lacpStatus;
    }

    public String getJoinTime() {
        return this.joinTime;
    }

    public void setJoinTime(String joinTime) {
        this.joinTime = joinTime;
    }

}