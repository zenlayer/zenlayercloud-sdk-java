package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 描述公网弹性IP的基本信息，包括IPv4地址，IP绑定的关系。
 */
public class EipInfo extends TeaModel {


    /**
     * EIP的唯一ID。
     */
    public String eipId;

    /**
     * EIP的名称。
     */
    public String name;

    /**
     * 节点ID。
     */
    public String regionId;

    /**
     * 对端节点ID。
     * 仅当IP为Remote IP时该字段有效。
     */
    public String peerRegionId;

    /**
     * 是否是默认类型。
     */
    public Boolean isDefault;

    /**
     * 是否为自定义地址。
     * true 表示该EIP的公网IP是从默认EIP池中手动指定的，计入自定义地址EIP配额；来自CIDR的EIP恒为false。
     */
    public Boolean isCustomized;

    /**
     * EIP的状态。
     */
    public String status;

    /**
     * 公网IP地址。
     */
    public List<String> publicIpAddresses;

    /**
     * EIP绑定的内网IP地址。
     */
    public String privateIpAddress;

    /**
     * EIP网络类型。
     * 表示该CIDR支持的公网IP线路类型。
     * 已废弃，请参考`networkLineType`。
     */
    @Deprecated
    public String eipV4Type;

    /**
     * EIP网络类型。
     * 表示该CIDR支持的公网IP线路类型。
     */
    public String networkLineType;

    /**
     * EIP的网络计费方式。
     */
    public String internetChargeType;

    /**
     * EIP来自的CIDR地址段ID。
     */
    public String cidrId;

    /**
     * 是否为Anycast IP。
     * 取所属CIDR地址段的标记，不来自CIDR的EIP为false。
     */
    public Boolean anycast;

    /**
     * EIP关联的网卡ID。
     * 该字段已废弃，请使用`associatedId`字段。
     */
    @Deprecated
    public String nicId;

    /**
     * EIP绑定的资源ID。
     * 可能为负载均衡ID、网卡ID或者NAT网关ID。
     */
    public String associatedId;

    /**
     * EIP资源类型。
     * 可能为负载均衡ID、网卡ID或者NAT网关ID。
     */
    public String associatedType;

    /**
     * EIP绑定的实例ID。
     * 当且仅当`associatedType`字段为`NIC`时可能有值。
     */
    public String instanceId;

    /**
     * EIP绑定类型。
     */
    public String bindType;

    /**
     * EIP流量包大小。
     * 仅当网络计费方式为流量计费时可取到值。
     * 该字段可能为null。
     */
    public Double flowPackage;

    /**
     * EIP多方向流量包列表。
     * 仅当网络计费方式为流量计费时可取到值。
     * 该字段可能为null。
     */
    public List<FlowPackageResponseItem> flowPackages;

    /**
     * EIP的带宽限速。
     * 单位为Mbps。
     */
    public Integer bandwidth;

    /**
     * 限速模式。
     */
    public String rateLimitMode;

    /**
     * EIP的地理位置信息。
     */
    public List<EipGeoInfo> eipGeoRefs;

    /**
     * EIP的封堵阈值。
     */
    public List<BlockInfo> blockInfoList;

    /**
     * EIP的创建时间。
     */
    public String createTime;

    /**
     * EIP的到期时间。
     * 该字段可能为null。
     */
    public String expiredTime;

    /**
     * EIP关联的资源组ID。
     */
    public String resourceGroupId;

    /**
     * EIP关联的资源组名称。
     */
    public String resourceGroupName;

    /**
     * EIP关联的带宽组ID。
     */
    public BandwidthClusterInfo bandwidthCluster;

    /**
     * EIP关联的标签。
     */
    public Tags tags;

    /**
     * EIP的带宽、流量包操作状态。
     */
    public OperationInfo operationInfo;

    /**
     * 掩码长度。
     * 32表示单IP，25–31表示IP块。
     */
    public Integer prefixLength;

    public String getEipId() {
        return this.eipId;
    }

    public void setEipId(String eipId) {
        this.eipId = eipId;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getPeerRegionId() {
        return this.peerRegionId;
    }

    public void setPeerRegionId(String peerRegionId) {
        this.peerRegionId = peerRegionId;
    }

    public Boolean getIsDefault() {
        return this.isDefault;
    }

    public void setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
    }

    public Boolean getIsCustomized() {
        return this.isCustomized;
    }

    public void setIsCustomized(Boolean isCustomized) {
        this.isCustomized = isCustomized;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<String> getPublicIpAddresses() {
        return this.publicIpAddresses;
    }

    public void setPublicIpAddresses(List<String> publicIpAddresses) {
        this.publicIpAddresses = publicIpAddresses;
    }

    public String getPrivateIpAddress() {
        return this.privateIpAddress;
    }

    public void setPrivateIpAddress(String privateIpAddress) {
        this.privateIpAddress = privateIpAddress;
    }

    @Deprecated
    public String getEipV4Type() {
        return this.eipV4Type;
    }

    @Deprecated
    public void setEipV4Type(String eipV4Type) {
        this.eipV4Type = eipV4Type;
    }

    public String getNetworkLineType() {
        return this.networkLineType;
    }

    public void setNetworkLineType(String networkLineType) {
        this.networkLineType = networkLineType;
    }

    public String getInternetChargeType() {
        return this.internetChargeType;
    }

    public void setInternetChargeType(String internetChargeType) {
        this.internetChargeType = internetChargeType;
    }

    public String getCidrId() {
        return this.cidrId;
    }

    public void setCidrId(String cidrId) {
        this.cidrId = cidrId;
    }

    public Boolean getAnycast() {
        return this.anycast;
    }

    public void setAnycast(Boolean anycast) {
        this.anycast = anycast;
    }

    @Deprecated
    public String getNicId() {
        return this.nicId;
    }

    @Deprecated
    public void setNicId(String nicId) {
        this.nicId = nicId;
    }

    public String getAssociatedId() {
        return this.associatedId;
    }

    public void setAssociatedId(String associatedId) {
        this.associatedId = associatedId;
    }

    public String getAssociatedType() {
        return this.associatedType;
    }

    public void setAssociatedType(String associatedType) {
        this.associatedType = associatedType;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public String getBindType() {
        return this.bindType;
    }

    public void setBindType(String bindType) {
        this.bindType = bindType;
    }

    public Double getFlowPackage() {
        return this.flowPackage;
    }

    public void setFlowPackage(Double flowPackage) {
        this.flowPackage = flowPackage;
    }

    public List<FlowPackageResponseItem> getFlowPackages() {
        return this.flowPackages;
    }

    public void setFlowPackages(List<FlowPackageResponseItem> flowPackages) {
        this.flowPackages = flowPackages;
    }

    public Integer getBandwidth() {
        return this.bandwidth;
    }

    public void setBandwidth(Integer bandwidth) {
        this.bandwidth = bandwidth;
    }

    public String getRateLimitMode() {
        return this.rateLimitMode;
    }

    public void setRateLimitMode(String rateLimitMode) {
        this.rateLimitMode = rateLimitMode;
    }

    public List<EipGeoInfo> getEipGeoRefs() {
        return this.eipGeoRefs;
    }

    public void setEipGeoRefs(List<EipGeoInfo> eipGeoRefs) {
        this.eipGeoRefs = eipGeoRefs;
    }

    public List<BlockInfo> getBlockInfoList() {
        return this.blockInfoList;
    }

    public void setBlockInfoList(List<BlockInfo> blockInfoList) {
        this.blockInfoList = blockInfoList;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getExpiredTime() {
        return this.expiredTime;
    }

    public void setExpiredTime(String expiredTime) {
        this.expiredTime = expiredTime;
    }

    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public void setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
    }

    public String getResourceGroupName() {
        return this.resourceGroupName;
    }

    public void setResourceGroupName(String resourceGroupName) {
        this.resourceGroupName = resourceGroupName;
    }

    public BandwidthClusterInfo getBandwidthCluster() {
        return this.bandwidthCluster;
    }

    public void setBandwidthCluster(BandwidthClusterInfo bandwidthCluster) {
        this.bandwidthCluster = bandwidthCluster;
    }

    public Tags getTags() {
        return this.tags;
    }

    public void setTags(Tags tags) {
        this.tags = tags;
    }

    public OperationInfo getOperationInfo() {
        return this.operationInfo;
    }

    public void setOperationInfo(OperationInfo operationInfo) {
        this.operationInfo = operationInfo;
    }

    public Integer getPrefixLength() {
        return this.prefixLength;
    }

    public void setPrefixLength(Integer prefixLength) {
        this.prefixLength = prefixLength;
    }

}