package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribePartnerDcNniCandidatesRequest extends TeaModel {


    /**
     * 合作伙伴数据中心的端口 ID。
     */
    public String portId;

    /**
     * 对端连接点所在的数据中心 ID。
     * 可通过 **DescribeDataCenters** 接口获取。
     */
    public String peerDcId;

    /**
     * 专线带宽。
     * 单位：Mbps。
     */
    public Integer bandwidth;

    public String getPortId() {
        return this.portId;
    }

    public void setPortId(String portId) {
        this.portId = portId;
    }

    public String getPeerDcId() {
        return this.peerDcId;
    }

    public void setPeerDcId(String peerDcId) {
        this.peerDcId = peerDcId;
    }

    public Integer getBandwidth() {
        return this.bandwidth;
    }

    public void setBandwidth(Integer bandwidth) {
        this.bandwidth = bandwidth;
    }

}