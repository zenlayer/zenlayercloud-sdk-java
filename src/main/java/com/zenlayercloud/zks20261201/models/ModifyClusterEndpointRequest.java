package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class ModifyClusterEndpointRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 是否开启API Server公网访问。
     * true：把一个公网IP绑定到集群的API负载均衡，开通公网访问，公网IP可新建或选择已有；false：从API负载均衡解绑并释放该公网IP，关闭公网访问，API负载均衡保留。
     */
    public Boolean endpointPublicAccess;

    /**
     * 选择已有的公网IP作为API Server的公网地址，不传则新建。
     * 仅开启公网访问时可传，传了就不能再传internetChargeType、networkLineType、bandwidthMbps、bandwidthClusterId。
     * 须与集群在同一节点、处于未绑定状态、调用者对其所在资源组有修改集群访问入口的权限，且为单个IPv4本地IP（不支持EIP Block和远端IP）。
     * 可通过调用 **zec:DescribeEips** 获取。
     */
    public String eipId;

    /**
     * 新建公网IP的网络计费方式。
     * 仅开启公网访问且不传eipId时可传，不传时使用平台默认的计费方式。
     */
    public String internetChargeType;

    /**
     * 新建公网IP的线路类型。
     * 仅开启公网访问且不传eipId时可传，不传时使用平台默认的线路。
     * 可通过调用 **zec:DescribeEipNetworkLineTypes** 查询节点支持的线路，**zec:DescribeEipInternetChargeTypes** 查询线路支持的计费方式。
     */
    public String networkLineType;

    /**
     * 新建公网IP的带宽上限，单位：Mbps。
     * 仅开启公网访问且不传eipId时可传。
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

    public Boolean getEndpointPublicAccess() {
        return this.endpointPublicAccess;
    }

    public void setEndpointPublicAccess(Boolean endpointPublicAccess) {
        this.endpointPublicAccess = endpointPublicAccess;
    }

    public String getEipId() {
        return this.eipId;
    }

    public void setEipId(String eipId) {
        this.eipId = eipId;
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