package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class CreateClusterRequest extends TeaModel {


    /**
     * 节点ID。
     * 可通过调用 **DescribeClusterRegions** 获取。
     */
    public String regionId;

    /**
     * 集群名称。
     * 1~63个字符，可包含数字、中文、英文字母和短划线（-），不能以短划线开头。
     * 不要求唯一。
     */
    public String clusterName;

    /**
     * 集群规格，决定控制面规模。
     * 可通过调用 **DescribeClusterSpecs** 获取。
     */
    public String clusterSpec;

    /**
     * Kubernetes版本。
     * 可通过调用 **DescribeKubernetesVersions** 获取可新建的版本。
     */
    public String kubernetesVersion;

    /**
     * 使用已有VPC时指定的VPC ID，须属于当前账号，且调用者对其所在资源组有创建集群的权限。
     * 可通过调用 **zec:DescribeVpcs** 获取。
     * 不传时系统为集群新建VPC。
     * 指定时必须同时传入subnetId和podSubnetIds，系统不会在该VPC中新建子网，但会在其中新建API负载均衡（选择NAT网关且该VPC中没有NAT网关时还会新建NAT网关；未传入securityGroupId时还会新建集群安全组），集群删除时不释放该VPC与您指定的子网。
     * 创建后不可修改。
     */
    public String vpcId;

    /**
     * 集群子网ID，集群的API负载均衡等资源使用该子网的地址。
     * 须属于vpcId且位于regionId指定的节点，须有IPv4网段，掩码长度不超过27且至少有16个可用IPv4地址（同时作为Pod子网时按Pod子网的要求），网段不能与该节点的平台保留网段重叠。
     * 指定vpcId时必填，未指定vpcId时不能传入。
     * 可通过调用 **zec:DescribeSubnets** 获取。
     */
    public String subnetId;

    /**
     * Pod子网ID列表，Pod直接使用这些子网的地址。
     * 1~5个，不能重复，可以包含subnetId。
     * 须属于vpcId且位于regionId指定的节点，须有IPv4网段，掩码长度不超过26且至少有32个可用IPv4地址，网段不能与该节点的平台保留网段重叠。
     * 指定vpcId时必填，未指定vpcId时不能传入。
     * 可通过调用 **zec:DescribeSubnets** 获取。
     */
    public List<String> podSubnetIds;

    /**
     * 集群资源所在的安全组ID，须属于当前账号，不要求与vpcId关联，系统新建VPC时也可传入。
     * 集群的控制面网卡、API负载均衡、新建的NAT网关使用该安全组，它也是容器网络插件Pod网卡安全组的默认值。
     * 可通过调用 **zec:DescribeSecurityGroups** 获取。
     * 不传时系统为集群新建安全组。
     * 集群删除时不释放您指定的安全组。
     * 系统不会修改该安全组的规则：开通API Server公网访问时，请放行入方向TCP 6443端口；出方向请允许访问公网，网络插件需要访问Zenlayer OpenAPI。
     */
    public String securityGroupId;

    /**
     * Service网段，须为网络地址（主机位全为0），掩码长度12～28，且位于10.0.0.0/8、172.16.0.0/12、192.168.0.0/16、100.64.0.0/10之一；不能与集群VPC的网段重叠（使用已有VPC时与该VPC的全部网段比较），也不能与该节点的平台保留网段重叠，创建后不可修改。
     * 不传时使用平台默认网段。
     */
    public String serviceCidr;

    /**
     * 容器网络类型，创建后不可修改。
     */
    public String containerNetworkType;

    /**
     * kube-proxy代理模式。
     * 不传时使用平台默认模式。
     */
    public String proxyMode;

    /**
     * 是否开通API Server公网访问。
     */
    public Boolean endpointPublicAccess;

    /**
     * 是否使用NAT网关作为集群公网出口。
     * 新建的NAT网关（按使用量CU计费）与出口EIP在您的账号下按后付费计费。
     * 使用已有VPC且该VPC中已有NAT网关时不新建，使用该NAT网关，并用它已绑定的EIP为集群子网和Pod子网配置SNAT规则。
     * 不传时使用平台默认值。
     */
    public Boolean natGatewayEnabled;

    /**
     * 创建时安装的组件。
     * 网络插件由containerNetworkType决定并由平台安装，不能在此指定；kube-proxy由平台安装，可以在此列出，但不能指定版本与配置；可为coredns、metrics-server等必装组件指定版本与配置。
     */
    public List<AddonConfig> addons;

    /**
     * 集群时区，IANA时区名。
     * 不传时使用节点所在地的时区。
     */
    public String timezone;

    /**
     * 资源组ID。
     * 不传时放入默认资源组。
     */
    public String resourceGroupId;

    /**
     * 创建时为集群绑定的标签。
     */
    public TagAssociation tags;

    /**
     * 市场营销的相关选项（促销码、POC代金券）。
     * 作用于集群管理费，并在创建过程中传给在您账号下新建的API负载均衡（含其公网IP）与NAT出口公网IP的订单；NAT网关不支持。
     * 可先通过 **InquiryPriceCreateCluster** 传入同一促销码确认管理费是否享受优惠。
     */
    public MarketingInfo marketingOptions;

    /**
     * 新建弹性公网IP的网络计费方式，作用于本次创建的全部公网IP：开启公网访问时API负载均衡的公网IP，以及开启NAT网关时的出口公网IP。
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

    /**
     * 集群维护设置。
     * 不传时不设置维护窗口，由平台安排维护时间。
     * 创建后可通过 **ModifyClusterAttribute** 修改。
     */
    public MaintenanceConfig maintenanceConfig;

    /**
     * 是否只预检请求。
     * 为true时只校验参数并补齐默认值，不创建集群，返回的各ID为null。
     */
    public Boolean dryRun;

    /**
     * 保证请求幂等性的客户端令牌，由您生成，最长64个字符，只能包含ASCII可打印字符，区分大小写，同一账号下同一接口内唯一。
     * 不传时不做幂等校验。
     * 使用相同的令牌与相同的参数重试时，返回首次成功请求的结果，不会重复执行；令牌相同而参数不同时返回 `INVALID_PARAMETER_CLIENT_TOKEN_REUSED`；首次请求仍在处理中时返回 `OPERATION_DENIED_REQUEST_IN_PROGRESS`，请稍后用同一令牌重试。
     * 只记录成功的请求：请求返回错误后可以用同一令牌重新提交。
     * 令牌至少保留24小时。
     * 受理后异步任务失败时，相同令牌仍返回原结果，需要重新执行时请使用新的令牌。
     */
    public String clientToken;

    public String getRegionId() {
        return this.regionId;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getClusterName() {
        return this.clusterName;
    }

    public void setClusterName(String clusterName) {
        this.clusterName = clusterName;
    }

    public String getClusterSpec() {
        return this.clusterSpec;
    }

    public void setClusterSpec(String clusterSpec) {
        this.clusterSpec = clusterSpec;
    }

    public String getKubernetesVersion() {
        return this.kubernetesVersion;
    }

    public void setKubernetesVersion(String kubernetesVersion) {
        this.kubernetesVersion = kubernetesVersion;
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

    public List<String> getPodSubnetIds() {
        return this.podSubnetIds;
    }

    public void setPodSubnetIds(List<String> podSubnetIds) {
        this.podSubnetIds = podSubnetIds;
    }

    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public void setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
    }

    public String getServiceCidr() {
        return this.serviceCidr;
    }

    public void setServiceCidr(String serviceCidr) {
        this.serviceCidr = serviceCidr;
    }

    public String getContainerNetworkType() {
        return this.containerNetworkType;
    }

    public void setContainerNetworkType(String containerNetworkType) {
        this.containerNetworkType = containerNetworkType;
    }

    public String getProxyMode() {
        return this.proxyMode;
    }

    public void setProxyMode(String proxyMode) {
        this.proxyMode = proxyMode;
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

    public List<AddonConfig> getAddons() {
        return this.addons;
    }

    public void setAddons(List<AddonConfig> addons) {
        this.addons = addons;
    }

    public String getTimezone() {
        return this.timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public void setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
    }

    public TagAssociation getTags() {
        return this.tags;
    }

    public void setTags(TagAssociation tags) {
        this.tags = tags;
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

    public MaintenanceConfig getMaintenanceConfig() {
        return this.maintenanceConfig;
    }

    public void setMaintenanceConfig(MaintenanceConfig maintenanceConfig) {
        this.maintenanceConfig = maintenanceConfig;
    }

    public Boolean getDryRun() {
        return this.dryRun;
    }

    public void setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
    }

    public String getClientToken() {
        return this.clientToken;
    }

    public void setClientToken(String clientToken) {
        this.clientToken = clientToken;
    }

}