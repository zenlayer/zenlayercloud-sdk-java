package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeClusterUsersResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 符合条件的用户总数。
     */
    public Integer totalCount;

    /**
     * 用户结果集，按最近一次授权的时间倒序。
     */
    public List<AuthorizedUserInfo> dataSet;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public Integer getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public List<AuthorizedUserInfo> getDataSet() {
        return this.dataSet;
    }

    public void setDataSet(List<AuthorizedUserInfo> dataSet) {
        this.dataSet = dataSet;
    }

}