package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DescribeClusterNodesRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 根据节点池ID过滤。
     */
    public String nodePoolId;

    /**
     * 根据节点池ID列表过滤。
     * 与 nodePoolId 同时传入时取并集。
     */
    public List<String> nodePoolIds;

    /**
     * 关键字，按节点名或实例ID模糊匹配。
     */
    public String keyword;

    /**
     * 根据实例ID列表过滤。
     */
    public List<String> instanceIds;

    /**
     * 根据节点名列表精确过滤。
     */
    public List<String> nodeNames;

    /**
     * 根据节点状态过滤。
     * 不传时不返回已释放的节点。
     */
    public String nodeStatus;

    /**
     * 根据节点在 Kubernetes 里的状态过滤，尚未获取到该状态的节点不会返回。
     * 节点就绪对应 nodeStatus=RUNNING 且 READY，未就绪对应 nodeStatus=RUNNING 且 NOT_READY。
     */
    public String k8sNodeStatus;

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

    public String getNodePoolId() {
        return this.nodePoolId;
    }

    public void setNodePoolId(String nodePoolId) {
        this.nodePoolId = nodePoolId;
    }

    public List<String> getNodePoolIds() {
        return this.nodePoolIds;
    }

    public void setNodePoolIds(List<String> nodePoolIds) {
        this.nodePoolIds = nodePoolIds;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public void setInstanceIds(List<String> instanceIds) {
        this.instanceIds = instanceIds;
    }

    public List<String> getNodeNames() {
        return this.nodeNames;
    }

    public void setNodeNames(List<String> nodeNames) {
        this.nodeNames = nodeNames;
    }

    public String getNodeStatus() {
        return this.nodeStatus;
    }

    public void setNodeStatus(String nodeStatus) {
        this.nodeStatus = nodeStatus;
    }

    public String getK8sNodeStatus() {
        return this.k8sNodeStatus;
    }

    public void setK8sNodeStatus(String k8sNodeStatus) {
        this.k8sNodeStatus = k8sNodeStatus;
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