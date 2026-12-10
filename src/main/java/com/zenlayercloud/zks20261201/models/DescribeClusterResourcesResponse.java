package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeClusterResourcesResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 集群关联的资源，按登记顺序返回，含已释放的资源。
     */
    public List<ClusterResource> resources;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<ClusterResource> getResources() {
        return this.resources;
    }

    public void setResources(List<ClusterResource> resources) {
        this.resources = resources;
    }

}