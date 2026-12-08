package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * CIDR信息详情。
 */
public class CidrInfo extends TeaModel {


    /**
     * CIDR ID。
     */
    public String cidrId;

    /**
     * CIDR所属的区域节点ID。
     */
    public String regionId;

    /**
     * CIDR的名称。
     */
    public String name;

    /**
     * CIDR地址块，例如：10.0.0.0/16。
     */
    public String cidrBlock;

    /**
     * CIDR中IP地址的总数量。
     */
    public Integer totalCount;

    /**
     * CIDR中已被使用的IP地址数量。
     * 已废弃，请参考`availableCount`。
     */
    @Deprecated
    public Integer usedCount;

    /**
     * CIDR的来源。
     * 如CONSOLE（属于zenlayer）或BYOIP（客户自带IP）。
     */
    public String source;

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
     * 子网掩码。
     * 表示CIDR的网络位长度。
     */
    public Integer netmask;

    /**
     * Pool的ID。
     * 表示该CIDR所属的公网IP池。
     */
    public String poolId;

    /**
     * CIDR的创建时间。
     */
    public String createTime;

    /**
     * CIDR的到期时间。
     */
    public String expiredTime;

    /**
     * 该CIDR所属的资源组。
     */
    public String resourceGroupId;

    /**
     * 该CIDR所属资源组的名称。
     */
    public String resourceGroupName;

    /**
     * CIDR的状态。
     */
    public String status;

    /**
     * ASN编号。
     * 仅当CIDR来源为BYOIP时存在。
     */
    public Integer asn;

    /**
     * 是否为Anycast IP。
     */
    public Boolean anycast;

    /**
     * 地址块在所在地域的宣告状态。
     * 仅当CIDR来源为BYOIP且已创建成功时存在，创建中或创建失败时不返回。
     */
    public String advertiseStatus;

    /**
     * 该CIDR地址段关联的标签。
     */
    public Tags tags;

    /**
     * ASN观测结果。
     * 仅当CIDR来源为BYOIP时存在。
     */
    public AsnObservationDetail asnObservation;

    /**
     * 该CIDR当前可创建的网段清单，按掩码长度分组统计数量。
     * 用于创建网段EIP前确认某个掩码长度是否还有可用网段。
     * 无可用网段时为空列表。
     */
    public List<AvailableCidrInfo> availableCidr;

    /**
     * CIDR中当前可用的IP地址数量（段内非`.0`/`.255`地址中未被占用的数量）。
     */
    public Integer availableCount;

    public String getCidrId() {
        return this.cidrId;
    }

    public void setCidrId(String cidrId) {
        this.cidrId = cidrId;
    }

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCidrBlock() {
        return this.cidrBlock;
    }

    public void setCidrBlock(String cidrBlock) {
        this.cidrBlock = cidrBlock;
    }

    public Integer getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    @Deprecated
    public Integer getUsedCount() {
        return this.usedCount;
    }

    @Deprecated
    public void setUsedCount(Integer usedCount) {
        this.usedCount = usedCount;
    }

    public String getSource() {
        return this.source;
    }

    public void setSource(String source) {
        this.source = source;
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

    public Integer getNetmask() {
        return this.netmask;
    }

    public void setNetmask(Integer netmask) {
        this.netmask = netmask;
    }

    public String getPoolId() {
        return this.poolId;
    }

    public void setPoolId(String poolId) {
        this.poolId = poolId;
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

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getAsn() {
        return this.asn;
    }

    public void setAsn(Integer asn) {
        this.asn = asn;
    }

    public Boolean getAnycast() {
        return this.anycast;
    }

    public void setAnycast(Boolean anycast) {
        this.anycast = anycast;
    }

    public String getAdvertiseStatus() {
        return this.advertiseStatus;
    }

    public void setAdvertiseStatus(String advertiseStatus) {
        this.advertiseStatus = advertiseStatus;
    }

    public Tags getTags() {
        return this.tags;
    }

    public void setTags(Tags tags) {
        this.tags = tags;
    }

    public AsnObservationDetail getAsnObservation() {
        return this.asnObservation;
    }

    public void setAsnObservation(AsnObservationDetail asnObservation) {
        this.asnObservation = asnObservation;
    }

    public List<AvailableCidrInfo> getAvailableCidr() {
        return this.availableCidr;
    }

    public void setAvailableCidr(List<AvailableCidrInfo> availableCidr) {
        this.availableCidr = availableCidr;
    }

    public Integer getAvailableCount() {
        return this.availableCount;
    }

    public void setAvailableCount(Integer availableCount) {
        this.availableCount = availableCount;
    }

}