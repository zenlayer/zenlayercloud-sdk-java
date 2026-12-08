package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 合作伙伴数据中心端口的合作对接信息。
 */
public class PartnerDcNniInfo extends TeaModel {


    /**
     * 所属合作伙伴。
     */
    public String partner;

    /**
     * 合作对接点所在的数据中心 ID。
     */
    public String zenDc;

    /**
     * 合作对接点所在的数据中心名称。
     */
    public String zenDcName;

    /**
     * 合作对接点所在的城市名称。
     */
    public String cityName;

    /**
     * 合作对接点的可用区。
     */
    public String availabilityZone;

    /**
     * 合作伙伴段时延（合作伙伴提供的月度中位值）。
     * 单位：ms。
     * 合作伙伴未提供时为空。
     */
    public Double partnerLatency;

    /**
     * 合作伙伴段连通性状态。
     * 按合作伙伴连接的生命周期判断，链路中断不一定能及时反映。
     */
    public String partnerSegmentStatus;

    public String getPartner() {
        return this.partner;
    }

    public void setPartner(String partner) {
        this.partner = partner;
    }

    public String getZenDc() {
        return this.zenDc;
    }

    public void setZenDc(String zenDc) {
        this.zenDc = zenDc;
    }

    public String getZenDcName() {
        return this.zenDcName;
    }

    public void setZenDcName(String zenDcName) {
        this.zenDcName = zenDcName;
    }

    public String getCityName() {
        return this.cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getAvailabilityZone() {
        return this.availabilityZone;
    }

    public void setAvailabilityZone(String availabilityZone) {
        this.availabilityZone = availabilityZone;
    }

    public Double getPartnerLatency() {
        return this.partnerLatency;
    }

    public void setPartnerLatency(Double partnerLatency) {
        this.partnerLatency = partnerLatency;
    }

    public String getPartnerSegmentStatus() {
        return this.partnerSegmentStatus;
    }

    public void setPartnerSegmentStatus(String partnerSegmentStatus) {
        this.partnerSegmentStatus = partnerSegmentStatus;
    }

}