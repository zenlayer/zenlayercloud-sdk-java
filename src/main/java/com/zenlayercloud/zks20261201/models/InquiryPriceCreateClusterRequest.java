package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class InquiryPriceCreateClusterRequest extends TeaModel {


    /**
     * 节点ID。
     * 可通过调用 **DescribeClusterRegions** 获取。
     */
    public String regionId;

    /**
     * 集群规格。
     * 与 **CreateCluster** 的同名参数一致，集群管理费按规格计价。
     * 可通过调用 **DescribeClusterSpecs** 获取。
     */
    public String clusterSpec;

    /**
     * 是否开通API Server公网访问。
     * 与 **CreateCluster** 的同名参数一致，开通时多一个公网负载均衡。
     */
    public Boolean endpointPublicAccess;

    /**
     * 是否创建NAT网关作为集群公网出口。
     * 与 **CreateCluster** 的同名参数一致，不传时使用平台默认值。
     */
    public Boolean natGatewayEnabled;

    /**
     * 市场营销的相关选项。
     * 询价只使用其中的促销码（discountCode），按促销码计算集群管理费的优惠，结果见discountCodeStatus；依赖资源的询价不支持促销码，resourcePrices为未使用促销码的价格。
     */
    public MarketingInfo marketingOptions;

    /**
     * 新建弹性公网IP的网络计费方式，与 **CreateCluster** 的同名参数一致，作用于开启公网访问时API负载均衡的公网IP和开启NAT网关时的出口公网IP。
     * 不传时使用平台默认的计费方式。
     * 都不新建公网IP（不开公网访问也不开NAT网关）时不能传。
     */
    public String internetChargeType;

    /**
     * 新建弹性公网IP的线路类型，同internetChargeType作用于本次创建的全部公网IP，不传时使用平台默认的线路。
     * 可通过调用 **zec:DescribeEipNetworkLineTypes** 查询节点支持的线路，**zec:DescribeEipInternetChargeTypes** 查询线路支持的计费方式。
     */
    public String networkLineType;

    /**
     * 新建弹性公网IP的带宽上限，单位：Mbps。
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

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getClusterSpec() {
        return this.clusterSpec;
    }

    public void setClusterSpec(String clusterSpec) {
        this.clusterSpec = clusterSpec;
    }

    public Boolean getEndpointPublicAccess() {
        return this.endpointPublicAccess;
    }

    public void setEndpointPublicAccess(Boolean endpointPublicAccess) {
        this.endpointPublicAccess = endpointPublicAccess;
    }

    public Boolean getNatGatewayEnabled() {
        return this.natGatewayEnabled;
    }

    public void setNatGatewayEnabled(Boolean natGatewayEnabled) {
        this.natGatewayEnabled = natGatewayEnabled;
    }

    public MarketingInfo getMarketingOptions() {
        return this.marketingOptions;
    }

    public void setMarketingOptions(MarketingInfo marketingOptions) {
        this.marketingOptions = marketingOptions;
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