package com.zenlayercloud.zlb20250401.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class CreateLoadBalancerRequest extends TeaModel {


    /**
     * 区域节点ID。
     * 可通过调用 **zec:DescribeRegions** 获取。
     */
    public String regionId;

    /**
     * 负载均衡后端服务器所属的VPC网络ID。
     * `vpcId`和`subnetId`至少指定一个。
     * 仅指定`subnetId`时，取该子网所属的VPC。
     * 可通过调用 **zec:DescribeVpcs** 获取。
     */
    public String vpcId;

    /**
     * 子网ID。
     * 可以通过调用 **zec:DescribeSubnets** 获取。
     * `vpcId`和`subnetId`至少指定一个。
     * 该子网需与`regionId`同区域，同时指定`vpcId`时还须属于该VPC。
     * `ipStackType`为`IPv4`时该子网需支持IPv4，用于分配健康检查内网IP，此参数可不指定（由系统在该VPC内选择）；为`IPv6`时该参数仅表示公网IPv6的来源子网：指定了`internetChargeType`时**必填**，且该子网需含公网IPv6网段（内网IPv6不满足），不指定将返回`MISSING_PARAMETER`；未指定`internetChargeType`时不生效。
     */
    public String subnetId;

    /**
     * 内网VIP的来源子网ID。
     * 可以通过调用 **zec:DescribeSubnets** 获取。
     * 指定后，每个负载均衡实例创建时从该子网自动分配1个内网VIP；不指定则创建时不分配内网VIP，可在创建后调用 **AddLoadBalancersPrivateIps** 添加。
     * 该子网需支持IPv4，与`regionId`同区域且属于负载均衡所在的VPC。
     * 仅`ipStackType`为`IPv4`时可指定。
     * `regionId`所在地域需支持负载均衡内网IP，可调用 **DescribeLoadBalancerRegions** 查看`supportPrivateIp`；不支持时返回`OPERATION_DENIED_LB_REGION_NOT_SUPPORT_PRIVATE_IP`。
     * 负载均衡内网IP需团队开通后使用，未开通时返回`OPERATION_DENIED_LB_PRIVATE_IP_NOT_ENABLED`。
     * 内网VIP与公网IP共同占用单个负载均衡的VIP配额。
     */
    public String privateIpSubnetId;

    /**
     * 健康检查内网源IP地址，数量必须为2。
     * 指定`subnetId`时，不填则从该子网中随机分配2个可用的内网IPv4地址作为健康检查源IP，每个负载均衡实例占用2个地址，该子网剩余可用内网IPv4地址不足时将返回`INVALID_SUBNET_IPV4_INSUFFICIENT`，分配结果可调用 **DescribeLoadBalancers** 查询。
     * 不指定`subnetId`时，此参数无效。
     * 仅`ipStackType`为`IPv4`时可指定：为`IPv6`时健康检查段由系统从该子网的公网IPv6网段自动分配，指定本参数将返回`INVALID_PARAMETER_CONFLICT`。
     */
    public List<String> healthCheckPrivateIps;

    /**
     * 负载均衡实例名称。
     * 长度为1～64个字符。
     */
    public String loadBalancerName;

    /**
     * IP堆栈类型。
     * 负载均衡实例只支持单栈，即`IPv4`或`IPv6`，不支持双栈。
     * 指定为`IPv6`时：指定`internetChargeType`表示创建时一并为每个实例分配1个公网IPv6网段，线路固定为BGP，此时`subnetId`必填、不能指定`networkLineType`；不指定则创建时不分配公网IPv6，之后可通过 **zlb:AssignLoadBalancerIpv6** 接口分配。
     * `IPv6`不能指定`eipIds`——EIP均为IPv4。
     */
    public String ipStackType;

    /**
     * 指定绑定到新建负载均衡实例的已有弹性公网IP的ID列表。
     * 支持单IP（掩码`/32`）与网段类型的EIP，可调用 **zec:DescribeEips** 查询。
     * 所有EIP需与`regionId`同区域且处于未绑定状态。
     * 指定此参数时，`internetChargeType`、`networkLineType`、`bandwidthMbps`、`trafficPackageSize`、`bandwidthClusterId`均不生效，系统不再为该实例新建EIP，且`number`只能为1。
     * 仅`ipStackType`为`IPv4`时可指定。
     */
    public List<String> eipIds;

    /**
     * IP网络计费模式。
     * 指定`eipIds`时该参数不生效。
     * `ipStackType`为`IPv6`时作用于创建时分配的公网IPv6。
     */
    public String internetChargeType;

    /**
     * IP的网络类型。
     * 已废弃，请使用`networkLineType`。
     */
    @Deprecated
    public String ipNetworkType;

    /**
     * IP的网络类型。
     * 仅`ipStackType`为`IPv4`时可指定；`IPv6`的线路固定为BGP，指定将返回`INVALID_PARAMETER_CONFLICT`。
     */
    public String networkLineType;

    /**
     * EIP的最大出带宽。单位为Mbps。最大限制通常为10000，如果有额外要求，请联系Support。当`internetChargeType`为`ByBandwidth`时，此参数必填。
     */
    public Integer bandwidthMbps;

    /**
     * 流量包大小。
     * 指定此参数时，IP网络计费模式(`internetChargeType`)需为`ByTrafficPackage`，否则该参数不生效。
     * 仅当计费周期为月时支持设置，小时计费不支持。
     */
    public Double trafficPackageSize;

    /**
     * 共享带宽包ID。
     * 指定此参数时，IP网络计费模式(`internetChargeType`)需为`BandwidthCluster`，否则该参数不生效。
     * 新建公网IP时，须为本账号下的共享带宽包，且其城市与线路须与负载均衡所在节点及公网IP的线路类型(`networkLineType`)一致。
     */
    public String bandwidthClusterId;

    /**
     * 资源组ID。
     * 如果不指定，则会创建在默认资源组。
     */
    public String resourceGroupId;

    /**
     * 创建负载均衡的个数。
     */
    public Integer number;

    /**
     * 市场活动的相关信息。
     */
    public MarketingInfo marketingOptions;

    /**
     * 创建负载均衡时关联的标签。
     * 注意：·关联`标签键`不能重复。
     */
    public TagAssociation tags;

    /**
     * 负载均衡实例绑定的安全组ID。
     * 可以通过调用 **zec:DescribeSecurityGroups** 获取。
     */
    public String securityGroupId;

    /**
     * 用于保证请求幂等性的字符串。
     * 由客户端生成，同一个账号下的不同请求不能重复。
     * 5分钟内使用同一个`clientToken`重复调用时，不会重复创建，直接返回首次调用的结果（即使其余参数不同）。
     * `dryRun`为`true`的预检请求不受此参数影响。
     */
    public String clientToken;

    /**
     * 是否只预检本次请求。
     * 为`true`时只做受理校验（子网、安全组、配额、内网VIP余量、带宽、共享带宽包、新建公网IP的库存等），不创建负载均衡、不产生订单；校验不通过时返回对应错误码，通过时`orderNumber`为空、`loadBalancerIds`为空列表。
     * 库存在预检之后仍可能被占用，实际创建时仍可能因库存不足失败。
     */
    public Boolean dryRun;

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    public void setVpcId(String vpcId) {
        this.vpcId = vpcId;
    }

    public String getSubnetId() {
        return this.subnetId;
    }

    public void setSubnetId(String subnetId) {
        this.subnetId = subnetId;
    }

    public String getPrivateIpSubnetId() {
        return this.privateIpSubnetId;
    }

    public void setPrivateIpSubnetId(String privateIpSubnetId) {
        this.privateIpSubnetId = privateIpSubnetId;
    }

    public List<String> getHealthCheckPrivateIps() {
        return this.healthCheckPrivateIps;
    }

    public void setHealthCheckPrivateIps(List<String> healthCheckPrivateIps) {
        this.healthCheckPrivateIps = healthCheckPrivateIps;
    }

    public String getLoadBalancerName() {
        return this.loadBalancerName;
    }

    public void setLoadBalancerName(String loadBalancerName) {
        this.loadBalancerName = loadBalancerName;
    }

    public String getIpStackType() {
        return this.ipStackType;
    }

    public void setIpStackType(String ipStackType) {
        this.ipStackType = ipStackType;
    }

    public List<String> getEipIds() {
        return this.eipIds;
    }

    public void setEipIds(List<String> eipIds) {
        this.eipIds = eipIds;
    }

    public String getInternetChargeType() {
        return this.internetChargeType;
    }

    public void setInternetChargeType(String internetChargeType) {
        this.internetChargeType = internetChargeType;
    }

    @Deprecated
    public String getIpNetworkType() {
        return this.ipNetworkType;
    }

    @Deprecated
    public void setIpNetworkType(String ipNetworkType) {
        this.ipNetworkType = ipNetworkType;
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

    public Double getTrafficPackageSize() {
        return this.trafficPackageSize;
    }

    public void setTrafficPackageSize(Double trafficPackageSize) {
        this.trafficPackageSize = trafficPackageSize;
    }

    public String getBandwidthClusterId() {
        return this.bandwidthClusterId;
    }

    public void setBandwidthClusterId(String bandwidthClusterId) {
        this.bandwidthClusterId = bandwidthClusterId;
    }

    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public void setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
    }

    public Integer getNumber() {
        return this.number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public MarketingInfo getMarketingOptions() {
        return this.marketingOptions;
    }

    public void setMarketingOptions(MarketingInfo marketingOptions) {
        this.marketingOptions = marketingOptions;
    }

    public TagAssociation getTags() {
        return this.tags;
    }

    public void setTags(TagAssociation tags) {
        this.tags = tags;
    }

    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public void setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
    }

    public String getClientToken() {
        return this.clientToken;
    }

    public void setClientToken(String clientToken) {
        this.clientToken = clientToken;
    }

    public Boolean getDryRun() {
        return this.dryRun;
    }

    public void setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
    }

}