package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeClusterUsersRequest extends TeaModel {


    /**
     * 集群ID，只统计该集群上的授权。
     * 不传则统计您可访问的全部集群上的授权（受资源组权限限制）。
     */
    public String clusterId;

    /**
     * 用户ID，只查询该用户。
     */
    public String userId;

    /**
     * 搜索关键字，按用户名或邮箱模糊匹配（也可填用户ID）。
     * 与 userId 同时给出时取交集。
     */
    public String keyword;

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

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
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