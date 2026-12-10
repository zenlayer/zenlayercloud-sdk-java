package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeClusterRolesRequest extends TeaModel {


    /**
     * 集群ID。
     * 传入后，返回结果中同时包含该集群里已有的自定义角色；不传只返回预置角色。
     */
    public String clusterId;

    /**
     * 命名空间。
     * 与 clusterId 同时传入时，额外返回该命名空间里已有的命名空间级自定义角色；不传只返回集群级的自定义角色。
     */
    public String namespace;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

}