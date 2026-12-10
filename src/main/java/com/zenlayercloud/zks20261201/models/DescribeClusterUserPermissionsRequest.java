package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeClusterUserPermissionsRequest extends TeaModel {


    /**
     * 用户ID，查询该用户在您可访问的集群上的授权（受资源组权限限制）。
     * 与 clusterId 二选一。
     */
    public String userId;

    /**
     * 集群ID，查询该集群上全部用户的授权。
     * 与 userId 二选一。
     */
    public String clusterId;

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

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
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