package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeClusterSpecsRequest extends TeaModel {


    /**
     * 节点ID，返回的管理费为该节点的价格。
     * 可通过调用 **DescribeClusterRegions** 获取。
     */
    public String regionId;

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

}