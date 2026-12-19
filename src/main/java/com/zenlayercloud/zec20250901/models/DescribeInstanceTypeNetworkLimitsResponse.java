package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DescribeInstanceTypeNetworkLimitsResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 实例规格的网络限制列表。
     */
    public List<InstanceTypeNetworkLimit> networkLimitSet;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<InstanceTypeNetworkLimit> getNetworkLimitSet() {
        return this.networkLimitSet;
    }

    public void setNetworkLimitSet(List<InstanceTypeNetworkLimit> networkLimitSet) {
        this.networkLimitSet = networkLimitSet;
    }

}