package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeClusterCredentialsRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 用户ID，只查询该用户的凭据。
     * 没有吊销凭据权限的调用者只能查询自己的凭据，传他人的用户ID时返回空列表。
     */
    public String userId;

    /**
     * 搜索关键字，按用户名或邮箱模糊匹配（也可填用户ID）。
     * 与 userId 同时给出时取交集。
     */
    public String keyword;

    /**
     * 凭据状态，只查询该状态的凭据。
     */
    public String status;

    /**
     * 访问方式，只查询该访问方式的凭据。
     */
    public String endpointType;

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

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEndpointType() {
        return this.endpointType;
    }

    public void setEndpointType(String endpointType) {
        this.endpointType = endpointType;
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