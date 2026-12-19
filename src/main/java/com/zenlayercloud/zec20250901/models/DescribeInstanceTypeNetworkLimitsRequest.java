package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DescribeInstanceTypeNetworkLimitsRequest extends TeaModel {


    /**
     * 要查询的实例规格列表。
     * 例如：z2a.cpu.1。
     * 当未传递时，返回全部实例规格。
     */
    public List<String> instanceTypes;

    public List<String> getInstanceTypes() {
        return this.instanceTypes;
    }

    public void setInstanceTypes(List<String> instanceTypes) {
        this.instanceTypes = instanceTypes;
    }

}