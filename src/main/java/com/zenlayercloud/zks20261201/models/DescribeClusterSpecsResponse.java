package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeClusterSpecsResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 可用于创建集群的规格，按展示顺序排列。
     */
    public List<ClusterSpecInfo> specs;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<ClusterSpecInfo> getSpecs() {
        return this.specs;
    }

    public void setSpecs(List<ClusterSpecInfo> specs) {
        this.specs = specs;
    }

}