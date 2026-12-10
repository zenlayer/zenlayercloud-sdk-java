package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DescribeClustersRequest extends TeaModel {


    /**
     * 根据集群ID列表过滤。
     */
    public List<String> clusterIds;

    /**
     * 根据集群名称过滤。
     * 首尾都加*时按名称包含匹配，只在末尾加*时按前缀匹配，否则精确匹配。
     */
    public String clusterName;

    /**
     * 根据节点ID过滤，满足任一即可。
     */
    public List<String> regionIds;

    /**
     * 根据VPC ID过滤。
     */
    public String vpcId;

    /**
     * 根据集群规格过滤，满足任一即可。
     */
    public List<String> clusterSpecs;

    /**
     * 根据集群状态过滤，满足任一即可。
     */
    public List<String> clusterStatuses;

    /**
     * 根据资源组ID过滤。
     */
    public String resourceGroupId;

    /**
     * 根据标签键进行搜索。
     * 最长不得超过20个标签键。
     */
    public List<String> tagKeys;

    /**
     * 根据标签进行搜索。
     * 最长不得超过20个标签。
     */
    public List<Tag> tags;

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

    public List<String> getClusterIds() {
        return this.clusterIds;
    }

    public void setClusterIds(List<String> clusterIds) {
        this.clusterIds = clusterIds;
    }

    public String getClusterName() {
        return this.clusterName;
    }

    public void setClusterName(String clusterName) {
        this.clusterName = clusterName;
    }

    public List<String> getRegionIds() {
        return this.regionIds;
    }

    public void setRegionIds(List<String> regionIds) {
        this.regionIds = regionIds;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    public void setVpcId(String vpcId) {
        this.vpcId = vpcId;
    }

    public List<String> getClusterSpecs() {
        return this.clusterSpecs;
    }

    public void setClusterSpecs(List<String> clusterSpecs) {
        this.clusterSpecs = clusterSpecs;
    }

    public List<String> getClusterStatuses() {
        return this.clusterStatuses;
    }

    public void setClusterStatuses(List<String> clusterStatuses) {
        this.clusterStatuses = clusterStatuses;
    }

    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public void setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
    }

    public List<String> getTagKeys() {
        return this.tagKeys;
    }

    public void setTagKeys(List<String> tagKeys) {
        this.tagKeys = tagKeys;
    }

    public List<Tag> getTags() {
        return this.tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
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