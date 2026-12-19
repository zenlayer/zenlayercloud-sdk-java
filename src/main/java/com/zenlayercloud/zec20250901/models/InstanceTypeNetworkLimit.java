package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;


/**
 * 描述一个实例规格的网络限制。
 */
public class InstanceTypeNetworkLimit extends TeaModel {


    /**
     * 实例规格。
     * 例如：z2a.cpu.1。
     */
    public String instanceType;

    /**
     * 该规格的实例最多可绑定的网卡数量，包含主网卡。
     */
    public Integer maxNicCount;

    /**
     * 每块网卡最多可分配的内网 IPv4 地址数量，包含网卡的主 IPv4 地址。
     */
    public Integer maxIpv4PerNic;

    public String getInstanceType() {
        return this.instanceType;
    }

    public void setInstanceType(String instanceType) {
        this.instanceType = instanceType;
    }

    public Integer getMaxNicCount() {
        return this.maxNicCount;
    }

    public void setMaxNicCount(Integer maxNicCount) {
        this.maxNicCount = maxNicCount;
    }

    public Integer getMaxIpv4PerNic() {
        return this.maxIpv4PerNic;
    }

    public void setMaxIpv4PerNic(Integer maxIpv4PerNic) {
        this.maxIpv4PerNic = maxIpv4PerNic;
    }

}