package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 同时在使用某个关联资源的其他集群。
 */
public class SharedCluster extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 集群名称。
     */
    public String clusterName;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getClusterName() {
        return this.clusterName;
    }

    public void setClusterName(String clusterName) {
        this.clusterName = clusterName;
    }

}