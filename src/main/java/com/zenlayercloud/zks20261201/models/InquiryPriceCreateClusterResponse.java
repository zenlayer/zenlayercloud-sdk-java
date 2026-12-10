package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class InquiryPriceCreateClusterResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 集群管理费的价格。
     */
    public PriceItem clusterPrice;

    /**
     * 集群依赖资源的价格。
     * 这些资源创建在您的账号下，按各自产品的后付费规则计费；为未使用促销码的价格。
     */
    public List<ClusterResourcePrice> resourcePrices;

    /**
     * 传入的促销码是否生效。
     */
    public String discountCodeStatus;

    /**
     * 集群管理费上生效的优惠，包括促销码带来的与账号已有的优惠；clusterPrice已按这些优惠计算。
     */
    public List<ClusterPriceDiscount> clusterPriceDiscounts;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public PriceItem getClusterPrice() {
        return this.clusterPrice;
    }

    public void setClusterPrice(PriceItem clusterPrice) {
        this.clusterPrice = clusterPrice;
    }

    public List<ClusterResourcePrice> getResourcePrices() {
        return this.resourcePrices;
    }

    public void setResourcePrices(List<ClusterResourcePrice> resourcePrices) {
        this.resourcePrices = resourcePrices;
    }

    public String getDiscountCodeStatus() {
        return this.discountCodeStatus;
    }

    public void setDiscountCodeStatus(String discountCodeStatus) {
        this.discountCodeStatus = discountCodeStatus;
    }

    public List<ClusterPriceDiscount> getClusterPriceDiscounts() {
        return this.clusterPriceDiscounts;
    }

    public void setClusterPriceDiscounts(List<ClusterPriceDiscount> clusterPriceDiscounts) {
        this.clusterPriceDiscounts = clusterPriceDiscounts;
    }

}