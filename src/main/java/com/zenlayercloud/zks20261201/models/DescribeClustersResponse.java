package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeClustersResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 符合条件的数据总数。
     */
    public Integer totalCount;

    /**
     * 集群结果集，按创建时间倒序。
     */
    public List<ClusterInfo> dataSet;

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

    public List<ClusterInfo> getDataSet() {
        return this.dataSet;
    }

    public void setDataSet(List<ClusterInfo> dataSet) {
        this.dataSet = dataSet;
    }

}