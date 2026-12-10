package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeClusterRegionsResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 支持创建集群的节点列表。
     */
    public List<ClusterRegion> regions;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<ClusterRegion> getRegions() {
        return this.regions;
    }

    public void setRegions(List<ClusterRegion> regions) {
        this.regions = regions;
    }

}