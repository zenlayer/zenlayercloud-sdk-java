package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DescribeLagAvailablePortsResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 可用的数据中心端口列表。
     */
    public List<LagAvailablePort> dataSet;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<LagAvailablePort> getDataSet() {
        return this.dataSet;
    }

    public void setDataSet(List<LagAvailablePort> dataSet) {
        this.dataSet = dataSet;
    }

}