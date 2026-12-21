package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeNodePoolInstanceTypesResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 可用于创建节点池的实例规格，按规格名排序。
     * 只按单节点可分配的 Pod 地址数过滤，不表示规格在某个可用区在售或有库存。
     */
    public List<NodePoolInstanceType> instanceTypes;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<NodePoolInstanceType> getInstanceTypes() {
        return this.instanceTypes;
    }

    public void setInstanceTypes(List<NodePoolInstanceType> instanceTypes) {
        this.instanceTypes = instanceTypes;
    }

}