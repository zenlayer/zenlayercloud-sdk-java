package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 集群依赖资源的一项价格。
 */
public class ClusterResourcePrice extends TeaModel {


    /**
     * 资源类型。
     */
    public String resourceType;

    /**
     * 同类资源的用途；无需区分时为null。
     */
    public String resourceRole;

    /**
     * 计费项。
     */
    public String priceType;

    /**
     * 流量方向，仅priceType为BANDWIDTH时有值：ALL（不区分方向）、LOCAL（境内）、INTERNATIONAL（境外）。
     */
    public String trafficType;

    /**
     * 价格。
     */
    public PriceItem price;

    public String getResourceType() {
        return this.resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public String getResourceRole() {
        return this.resourceRole;
    }

    public void setResourceRole(String resourceRole) {
        this.resourceRole = resourceRole;
    }

    public String getPriceType() {
        return this.priceType;
    }

    public void setPriceType(String priceType) {
        this.priceType = priceType;
    }

    public String getTrafficType() {
        return this.trafficType;
    }

    public void setTrafficType(String trafficType) {
        this.trafficType = trafficType;
    }

    public PriceItem getPrice() {
        return this.price;
    }

    public void setPrice(PriceItem price) {
        this.price = price;
    }

}