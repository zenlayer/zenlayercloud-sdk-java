package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 可用于创建节点池的实例规格。
 */
public class NodePoolInstanceType extends TeaModel {


    /**
     * 实例规格。
     */
    public String instanceType;

    /**
     * 该规格单节点最大 Pod 数的上限，也是不填 maxPods 时的取值：单节点可分配的 Pod 地址数，加上每个节点都有、使用节点网络的系统 Pod 数。
     */
    public Integer maxPods;

    public String getInstanceType() {
        return this.instanceType;
    }

    public void setInstanceType(String instanceType) {
        this.instanceType = instanceType;
    }

    public Integer getMaxPods() {
        return this.maxPods;
    }

    public void setMaxPods(Integer maxPods) {
        this.maxPods = maxPods;
    }

}