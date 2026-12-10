package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


public class DescribeClusterDetailResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 集群信息。
     */
    public ClusterInfo cluster;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public ClusterInfo getCluster() {
        return this.cluster;
    }

    public void setCluster(ClusterInfo cluster) {
        this.cluster = cluster;
    }

}