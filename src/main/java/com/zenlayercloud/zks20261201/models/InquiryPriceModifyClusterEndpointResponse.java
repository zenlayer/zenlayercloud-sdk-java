package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class InquiryPriceModifyClusterEndpointResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 新建公网IP的价格，包括公网IP的保有费用和带宽或流量费用。
     * 公网IP创建在您的账号下，按后付费规则计费。
     */
    public List<ClusterResourcePrice> resourcePrices;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<ClusterResourcePrice> getResourcePrices() {
        return this.resourcePrices;
    }

    public void setResourcePrices(List<ClusterResourcePrice> resourcePrices) {
        this.resourcePrices = resourcePrices;
    }

}