package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class InquiryPriceModifyClusterEndpointRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 新建公网IP的网络计费方式。
     * 与 **ModifyClusterEndpoint** 的同名参数一致，不传时使用平台默认的计费方式。
     */
    public String internetChargeType;

    /**
     * 新建公网IP的线路类型。
     * 与 **ModifyClusterEndpoint** 的同名参数一致，不传时使用平台默认的线路。
     */
    public String networkLineType;

    /**
     * 新建公网IP的带宽上限，单位：Mbps。
     * 与 **ModifyClusterEndpoint** 的同名参数一致，internetChargeType为ByBandwidth时必填。
     */
    public Integer bandwidthMbps;

    /**
     * 共享带宽包ID。
     * 与 **ModifyClusterEndpoint** 的同名参数一致，internetChargeType为BandwidthCluster时必填，其余计费方式不能传。
     */
    public String bandwidthClusterId;

    /**
     * 与 **ModifyClusterEndpoint** 的同名参数一致。
     * 流量包大小，单位：TB。
     * internetChargeType为ByTrafficPackage时可传，值为0或0.1的倍数，超出流量包的部分按流量计费；作用于本次新建的每个公网IP（各购买一份）。
     * 仅按月结算的账号支持，按小时结算的账号不能传。
     * 其余计费方式不能传。
     */
    public Double trafficPackageSize;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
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