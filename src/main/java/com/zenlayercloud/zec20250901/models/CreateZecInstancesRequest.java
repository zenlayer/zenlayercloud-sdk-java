package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class CreateZecInstancesRequest extends TeaModel {


    /**
     * 可用区ID。
     * 可通过调用 **DescribeZones** 获取。
     */
    public String zoneId;

    /**
     * 指定有效的镜像ID。
     * 可以通过调用 **DescribeImages** 从返回的imageId字段获取。
     */
    public String imageId;

    /**
     * 设置操作系统的时区。
     * 如果未指定，将使用区域所在的时区。
     */
    public String timeZone;

    /**
     * 实例机型。
     * 普通实例取值可通过 **DescribeZoneInstanceConfigInfos** 获得；GPU实例取值可通过 **DescribeZoneGpuInstanceConfigInfos** 获得。
     */
    public String instanceType;

    /**
     * 实例显示名称。
     * 范围2到63个字符。
     * 仅支持输入字母、数字、英文句点(.)、下划线(_)、斜杠(/)和连字符(-)。
     * 且必须以数字或字母开头和结尾。
     * 购买多台实例，可以指定模式串[begin_number,bits]。
     * begin_number：有序数值的起始值，取值支持[0,99999]，默认值为0。
     * bits：有序数值所占的位数，取值支持[1,6]，默认值为6。
     * 注意模式串中不得有空格。
     * 购买1台时，例如server-[3,3]实例显示为server-003；购买2台时，实例显示名分别为server-003，server-004。
     * 支持指定多个模式串，如server-[3,3]-[1,1]。
     * 默认值为instance。
     */
    public String instanceName;

    /**
     * 实例的密码。
     * 与keyId必须指定其中的一种（Windows和Generic类型的镜像无法指定密码和key）。
     * 必须同时包含以下3类字符：大小写字母（a-z、A-Z）、数字（0-9）、特殊字符（~!@$^*-_=+）。
     */
    public String password;

    /**
     * 密钥ID。
     * 与password必须指定其中的一种（Windows和Generic类型的镜像无法指定密码和key）。
     * 可调用 **ccs:DescribeKeyPairs** 来获得最新的密钥对信息。
     * 关联密钥后，就可以通过对应的私钥来访问实例；密钥与密码不能同时指定，同时Windows操作系统不支持指定密钥。
     * 示例值：key-YWD2QFOl。
     */
    public String keyId;

    /**
     * 网卡模式。
     */
    public String nicNetworkType;

    /**
     * 要创建的实例数量。
     */
    public Integer instanceCount;

    /**
     * 实例系统盘配置信息。
     * 若不指定该参数，则按照系统默认值进行分配。
     * 即操作系统要求的最小大小。
     */
    public SystemDisk systemDisk;

    /**
     * 实例数据盘配置信息。若不指定该参数，则默认不额外购买数据盘。列表中每一项对应一块独立的数据盘，数据盘总数量受团队配额限制。
     */
    public List<DataDisk> dataDisks;

    /**
     * 实例本地盘配置信息。
     * 若不指定该参数，则不购买本地盘。
     * 本地盘只能在创建实例时购买，随实例删除而删除，不支持卸载、扩容和快照。
     * 列表中每一项对应一种规格，可通过`diskAmount`指定同规格的数量。
     * 可售规格可通过调用 **DescribeLocalDiskSpecs** 获取，本地盘数量与容量计入团队的云盘配额。
     */
    public List<LocalDisk> localDisks;

    /**
     * 要配置在实例主网卡的安全组ID。
     * 目前只能关联1个安全组。
     * 如果未指定，会默认用VPC关联的安全组。
     * 可通过调用 **DescribeSecurityGroups** 获取。
     */
    public String securityGroupId;

    /**
     * 创建实例时加入的置放组ID。
     * 如不指定则不加入任何置放组。
     * 置放组须与实例所属可用区一致。
     */
    public String placementGroupId;

    /**
     * 子网ID。
     * 可通过调用 **DescribeSubnets** 获取。
     */
    public String subnetId;

    /**
     * 分配的内网起始IP。
     * 如果该IP已被占用，则依次向后分配。
     */
    public String lanIp;

    /**
     * 是否安装启动Agent。
     */
    public Boolean enableAgent;

    /**
     * 是否开启IP转发。
     */
    public Boolean enableIpForward;

    /**
     * 公网IP的网络计费类型。
     * 如果不指定，则不会分配公网IP地址。
     */
    public String internetChargeType;

    /**
     * 流量包订购大小。
     * 单位为TB。
     * 该值必须在`internetChargeType = ByTrafficPackage`时才会生效。
     * 当`ipStackType`为`IPv4_IPv6`时，流量包大小作用于IPv4。
     */
    public Double trafficPackageSize;

    /**
     * 公网出带宽上限。
     * 单位：Mbps。
     * 当分配公网IP时需要指定。
     */
    public Integer bandwidth;

    /**
     * 公网IP的绑定模式。
     * 当分配公网IP时需要指定。
     * 绑定网段(Block)型EIP时只能使用`Passthrough`，必须显式指定（不能省略，省略等价于`FullNat`会被拒绝）。
     */
    public String eipBindType;

    /**
     * 分配已有的EIP到实例上。
     * IP数量必须和创建的实例数量一致。
     * 如果指定该字段，则不会新建EIP，`networkLineType`等相关字段将不生效。
     * 请确保创建的网卡`ipStackType`包含`IPv4`。
     * 可通过调用 **DescribeEips** 获取。
     */
    public List<String> eipIds;

    /**
     * 公网IPv4的线路类型。
     * 当分配公网IP时需要指定。
     * 请确保所选子网的堆栈类型支持`IPv4`。
     * 已废弃，请使用`networkLineType`。
     */
    @Deprecated
    public String eipV4Type;

    /**
     * 设置IP堆栈类型。
     * 如果不指定，当子网堆栈类型IPv4或IPv4_IPv6时，默认使用IPv4。
     */
    public String ipStackType;

    /**
     * 公网IPv4的线路类型。
     * 当分配公网IP时需要指定。
     * 请确保所选子网的堆栈类型支持`IPv4`。
     */
    public String networkLineType;

    /**
     * 公网IPv4/IPv6加入的共享带宽包ID。
     * 当网络计费方式是共享带宽包计费(`BandwidthCluster`)时需要指定。
     * 新建公网IPv4时，须为本账号下的共享带宽包，且其城市与线路须与实例所在节点及公网IPv4的线路类型(`networkLineType`)一致。
     */
    public String clusterId;

    /**
     * 公网IPv6加入的共享带宽包ID。
     * 网络计费方式是共享带宽包计费(`BandwidthCluster`)时且`ipStackType`设定为IPv4_IPv6时需要指定。
     * 如果不指定，则默认使用`clusterId`。
     * 该字段一般用于IPv4/IPv6所属不同共享带宽包。
     */
    public String ipv6ClusterId;

    /**
     * 创建后实例所在的资源组ID，如不指定则放入默认资源组。
     */
    public String resourceGroupId;

    /**
     * 市场营销的相关选项。
     */
    public MarketingInfo marketingOptions;

    /**
     * 创建实例时关联的标签。
     * 注意：·关联`标签键`不能重复。
     */
    public TagAssociation tags;

    /**
     * 实例初始化自定义脚本。
     * 需使用Base64编码后传入，解码后大小需小于64KiB。
     */
    public String userData;

    /**
     * 实例选项配置。
     */
    public InstanceOptions instanceOptions;

    /**
     * 是否只预检本次请求。
     * 为`true`时只做受理校验（规格、镜像、子网余量、磁盘、配额、带宽、共享带宽包、库存等），不创建实例、不产生订单；校验不通过时返回对应错误码，通过时`orderNumber`为空、`instanceIdSet`与`instances`为空列表。
     * 库存在预检之后仍可能被占用，实际创建时仍可能因库存不足失败。
     */
    public Boolean dryRun;

    public String getZoneId() {
        return this.zoneId;
    }

    public void setZoneId(String zoneId) {
        this.zoneId = zoneId;
    }

    public String getImageId() {
        return this.imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public String getTimeZone() {
        return this.timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public String getInstanceType() {
        return this.instanceType;
    }

    public void setInstanceType(String instanceType) {
        this.instanceType = instanceType;
    }

    public String getInstanceName() {
        return this.instanceName;
    }

    public void setInstanceName(String instanceName) {
        this.instanceName = instanceName;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getKeyId() {
        return this.keyId;
    }

    public void setKeyId(String keyId) {
        this.keyId = keyId;
    }

    public String getNicNetworkType() {
        return this.nicNetworkType;
    }

    public void setNicNetworkType(String nicNetworkType) {
        this.nicNetworkType = nicNetworkType;
    }

    public Integer getInstanceCount() {
        return this.instanceCount;
    }

    public void setInstanceCount(Integer instanceCount) {
        this.instanceCount = instanceCount;
    }

    public SystemDisk getSystemDisk() {
        return this.systemDisk;
    }

    public void setSystemDisk(SystemDisk systemDisk) {
        this.systemDisk = systemDisk;
    }

    public List<DataDisk> getDataDisks() {
        return this.dataDisks;
    }

    public void setDataDisks(List<DataDisk> dataDisks) {
        this.dataDisks = dataDisks;
    }

    public List<LocalDisk> getLocalDisks() {
        return this.localDisks;
    }

    public void setLocalDisks(List<LocalDisk> localDisks) {
        this.localDisks = localDisks;
    }

    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public void setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
    }

    public String getPlacementGroupId() {
        return this.placementGroupId;
    }

    public void setPlacementGroupId(String placementGroupId) {
        this.placementGroupId = placementGroupId;
    }

    public String getSubnetId() {
        return this.subnetId;
    }

    public void setSubnetId(String subnetId) {
        this.subnetId = subnetId;
    }

    public String getLanIp() {
        return this.lanIp;
    }

    public void setLanIp(String lanIp) {
        this.lanIp = lanIp;
    }

    public Boolean getEnableAgent() {
        return this.enableAgent;
    }

    public void setEnableAgent(Boolean enableAgent) {
        this.enableAgent = enableAgent;
    }

    public Boolean getEnableIpForward() {
        return this.enableIpForward;
    }

    public void setEnableIpForward(Boolean enableIpForward) {
        this.enableIpForward = enableIpForward;
    }

    public String getInternetChargeType() {
        return this.internetChargeType;
    }

    public void setInternetChargeType(String internetChargeType) {
        this.internetChargeType = internetChargeType;
    }

    public Double getTrafficPackageSize() {
        return this.trafficPackageSize;
    }

    public void setTrafficPackageSize(Double trafficPackageSize) {
        this.trafficPackageSize = trafficPackageSize;
    }

    public Integer getBandwidth() {
        return this.bandwidth;
    }

    public void setBandwidth(Integer bandwidth) {
        this.bandwidth = bandwidth;
    }

    public String getEipBindType() {
        return this.eipBindType;
    }

    public void setEipBindType(String eipBindType) {
        this.eipBindType = eipBindType;
    }

    public List<String> getEipIds() {
        return this.eipIds;
    }

    public void setEipIds(List<String> eipIds) {
        this.eipIds = eipIds;
    }

    @Deprecated
    public String getEipV4Type() {
        return this.eipV4Type;
    }

    @Deprecated
    public void setEipV4Type(String eipV4Type) {
        this.eipV4Type = eipV4Type;
    }

    public String getIpStackType() {
        return this.ipStackType;
    }

    public void setIpStackType(String ipStackType) {
        this.ipStackType = ipStackType;
    }

    public String getNetworkLineType() {
        return this.networkLineType;
    }

    public void setNetworkLineType(String networkLineType) {
        this.networkLineType = networkLineType;
    }

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getIpv6ClusterId() {
        return this.ipv6ClusterId;
    }

    public void setIpv6ClusterId(String ipv6ClusterId) {
        this.ipv6ClusterId = ipv6ClusterId;
    }

    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public void setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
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

    public String getUserData() {
        return this.userData;
    }

    public void setUserData(String userData) {
        this.userData = userData;
    }

    public InstanceOptions getInstanceOptions() {
        return this.instanceOptions;
    }

    public void setInstanceOptions(InstanceOptions instanceOptions) {
        this.instanceOptions = instanceOptions;
    }

    public Boolean getDryRun() {
        return this.dryRun;
    }

    public void setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
    }

}