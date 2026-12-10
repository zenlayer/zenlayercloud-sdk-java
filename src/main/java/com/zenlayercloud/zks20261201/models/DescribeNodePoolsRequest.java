package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DescribeNodePoolsRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 根据节点池ID列表过滤。
     */
    public List<String> nodePoolIds;

    /**
     * 根据节点池名称精确过滤。
     */
    public String nodePoolName;

    /**
     * 返回的分页大小。
     * 默认为 20，最大为 100。
     */
    public Integer pageSize;

    /**
     * 返回的分页数。
     * 默认为 1，最大为 1000000。
     */
    public Integer pageNum;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public List<String> getNodePoolIds() {
        return this.nodePoolIds;
    }

    public void setNodePoolIds(List<String> nodePoolIds) {
        this.nodePoolIds = nodePoolIds;
    }

    public String getNodePoolName() {
        return this.nodePoolName;
    }

    public void setNodePoolName(String nodePoolName) {
        this.nodePoolName = nodePoolName;
    }

    public Integer getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNum() {
        return this.pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

}