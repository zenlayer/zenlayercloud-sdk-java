package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 合作对接点候选。
 */
public class PartnerDcNniCandidate extends TeaModel {


    /**
     * 合作对接点所在的数据中心 ID。
     * 创建专线时原样填入 partnerDcNni.zenDc。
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
     * 创建专线时原样填入 partnerDcNni.availabilityZone。
     */
    public String availabilityZone;

    /**
     * 标签，可能为空。
     * 可能的值：<br/>RECOMMENDED：推荐。
     * <br/>LOWEST_LATENCY：总时延最低。
     * <br/>LOWEST_PRICE：总价最低。
     * <br/>推荐项可能同时带有其他标签。
     */
    public List<String> tags;

    /**
     * 该合作对接点当前可用的最大带宽。
     * 单位：Mbps。
     */
    public Integer availableBandwidth;

    /**
     * 合作伙伴段时延（合作伙伴提供的月度中位值）。
     * 单位：ms。
     * 合作伙伴未提供时为空。
     */
    public Double partnerLatency;

    /**
     * 骨干段时延，即合作对接点到对端数据中心的时延。
     * 单位：ms。
     */
    public Double backboneLatency;

    /**
     * 总时延。
     * 单位：ms。
     */
    public Double totalLatency;

    /**
     * 二层网络专线带宽价格。
     * 对端为合作伙伴数据中心、按同城 Zenlayer 数据中心估算时可能为空。
     */
    public PriceItem privateConnectPrice;

    /**
     * 合作伙伴连接价格。
     */
    public PriceItem connectionPrice;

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

    public List<String> getTags() {
        return this.tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public Integer getAvailableBandwidth() {
        return this.availableBandwidth;
    }

    public void setAvailableBandwidth(Integer availableBandwidth) {
        this.availableBandwidth = availableBandwidth;
    }

    public Double getPartnerLatency() {
        return this.partnerLatency;
    }

    public void setPartnerLatency(Double partnerLatency) {
        this.partnerLatency = partnerLatency;
    }

    public Double getBackboneLatency() {
        return this.backboneLatency;
    }

    public void setBackboneLatency(Double backboneLatency) {
        this.backboneLatency = backboneLatency;
    }

    public Double getTotalLatency() {
        return this.totalLatency;
    }

    public void setTotalLatency(Double totalLatency) {
        this.totalLatency = totalLatency;
    }

    public PriceItem getPrivateConnectPrice() {
        return this.privateConnectPrice;
    }

    public void setPrivateConnectPrice(PriceItem privateConnectPrice) {
        this.privateConnectPrice = privateConnectPrice;
    }

    public PriceItem getConnectionPrice() {
        return this.connectionPrice;
    }

    public void setConnectionPrice(PriceItem connectionPrice) {
        this.connectionPrice = connectionPrice;
    }

}