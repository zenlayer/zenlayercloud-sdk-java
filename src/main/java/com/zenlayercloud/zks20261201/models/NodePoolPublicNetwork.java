package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 节点的公网IP配置。只支持为节点新建公网IP，不支持绑定已有公网IP；公网IP随节点创建、随节点释放。
 */
public class NodePoolPublicNetwork extends TeaModel {


    /**
     * 是否为节点分配公网IP。
     * 传false时不能再传下面的任何字段。
     */
    public Boolean enabled;

    /**
     * 公网IP的网络计费方式。
     * 不传时使用平台默认的计费方式。
     */
    public String internetChargeType;

    /**
     * 公网IP的线路类型。
     * 不传时使用平台默认的线路。
     * 可通过调用 **zec:DescribeEipNetworkLineTypes** 查询节点支持的线路，**zec:DescribeEipInternetChargeTypes** 查询线路支持的计费方式。
     */
    public String networkLineType;

    /**
     * 公网IP的带宽上限，单位：Mbps。
     * internetChargeType为ByBandwidth时必填，作为计费带宽；其余计费方式下只限速、不影响价格，不传时按公网IP产品的默认值。
     */
    public Integer bandwidthMbps;

    /**
     * 共享带宽包ID。
     * internetChargeType为BandwidthCluster时必填，其余计费方式不能传。
     */
    public String bandwidthClusterId;

    /**
     * 流量包大小，单位：TB。
     * internetChargeType为ByTrafficPackage时可传，值为0或0.1的倍数，超出流量包的部分按流量计费；作用于每个新建节点的公网IP（各购买一份）。
     * 仅按月结算的账号支持，按小时结算的账号不能传。
     * 其余计费方式不能传。
     */
    public Double trafficPackageSize;

    public Boolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getInternetChargeType() {
        return this.internetChargeType;
    }

    public void setInternetChargeType(String internetChargeType) {
        this.internetChargeType = internetChargeType;
    }

    public String getNetworkLineType() {
        return this.networkLineType;
    }

    public void setNetworkLineType(String networkLineType) {
        this.networkLineType = networkLineType;
    }

    public Integer getBandwidthMbps() {
        return this.bandwidthMbps;
    }

    public void setBandwidthMbps(Integer bandwidthMbps) {
        this.bandwidthMbps = bandwidthMbps;
    }

    public String getBandwidthClusterId() {
        return this.bandwidthClusterId;
    }

    public void setBandwidthClusterId(String bandwidthClusterId) {
        this.bandwidthClusterId = bandwidthClusterId;
    }

    public Double getTrafficPackageSize() {
        return this.trafficPackageSize;
    }

    public void setTrafficPackageSize(Double trafficPackageSize) {
        this.trafficPackageSize = trafficPackageSize;
    }

}