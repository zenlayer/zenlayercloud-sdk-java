package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 集群的Pod子网。
 */
public class ClusterPodSubnet extends TeaModel {


    /**
     * 子网ID。
     */
    public String subnetId;

    /**
     * 子网网段。
     * 查询失败时为null。
     */
    public String subnetCidr;

    public String getSubnetId() {
        return this.subnetId;
    }

    public void setSubnetId(String subnetId) {
        this.subnetId = subnetId;
    }

    public String getSubnetCidr() {
        return this.subnetCidr;
    }

    public void setSubnetCidr(String subnetCidr) {
        this.subnetCidr = subnetCidr;
    }

}