package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 集群信息。
 */
public class ClusterInfo extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 集群名称。
     */
    public String clusterName;

    /**
     * 节点ID。
     */
    public String regionId;

    /**
     * 系统为集群创建的VPC ID。
     */
    public String vpcId;

    /**
     * 系统为集群创建的VPC的网段。
     * 使用已有VPC创建的集群为null。
     */
    public String vpcCidr;

    /**
     * 系统为集群创建的子网ID。
     */
    public String subnetId;

    /**
     * 集群子网的网段。
     */
    public String subnetCidr;

    /**
     * Pod子网，容器网络为VPC_NATIVE时Pod地址从这些子网分配，包含修改CNI组件后的变更。
     * 只在 **DescribeClusterDetail** 中返回，**DescribeClusters** 中为null。
     */
    public List<ClusterPodSubnet> podSubnets;

    /**
     * 系统为集群创建的安全组ID。
     */
    public String securityGroupId;

    /**
     * 是否创建了NAT网关作为集群公网出口。
     */
    public Boolean natGatewayEnabled;

    /**
     * 集群规格。
     */
    public String clusterSpec;

    /**
     * 集群规格的展示名，按请求语言返回。
     * 取集群创建时所用规格的展示名，没有时为null。
     */
    public String specName;

    /**
     * 集群状态。
     * 集群在回收站中为RECYCLE，从回收站恢复后回到进回收站前的状态。
     */
    public String clusterStatus;

    /**
     * 创建集群时的Kubernetes版本。
     */
    public String initVersion;

    /**
     * 当前Kubernetes版本。
     */
    public String currentVersion;

    /**
     * 容器网络类型。
     */
    public String containerNetworkType;

    /**
     * Service网段。
     */
    public String serviceCidr;

    /**
     * kube-proxy代理模式。
     */
    public String proxyMode;

    /**
     * 是否开通API Server公网访问。
     * 公网访问地址创建完成前，apiServerEndpoint.internetEndpoint为null。
     */
    public Boolean endpointPublicAccess;

    /**
     * API Server访问地址。
     */
    public ApiServerEndpoint apiServerEndpoint;

    /**
     * Worker节点数，只计加入中与运行中的节点，不含加入失败和删除中的节点。
     */
    public Integer nodeCount;

    /**
     * 集群时区。
     */
    public String timezone;

    /**
     * 集群所属的资源组信息。
     */
    public ResourceGroupInfo resourceGroup;

    /**
     * 集群绑定的标签。
     */
    public Tags tags;

    /**
     * 集群的回收站信息。
     * 集群不在回收站时为null；状态为WAIT时只允许删除集群，其他修改操作返回OPERATION_FAILED_FOR_RECYCLE_RESOURCE。
     */
    public ClusterRecycleInfo recycleInfo;

    /**
     * 集群的维护策略：设置了维护窗口时，平台例行维护只在窗口内进行；未设置时由平台安排维护时间。
     * 只在查询集群详情时返回。
     */
    public MaintenancePolicyInfo maintenancePolicy;

    /**
     * 集群创建时间。
     */
    public String createTime;

    /**
     * 集群最近更新时间。
     */
    public String updateTime;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getClusterName() {
        return this.clusterName;
    }

    public void setClusterName(String clusterName) {
        this.clusterName = clusterName;
    }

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

    public String getVpcCidr() {
        return this.vpcCidr;
    }

    public void setVpcCidr(String vpcCidr) {
        this.vpcCidr = vpcCidr;
    }

    public String getSubnetId() {
        return this.subnetId;
    }

    public void setSubnetId(String subnetId) {
        this.subnetId = subnetId;
    }

    public String getSubnetCidr() {
        return this.subnetCidr;
    }

    public void setSubnetCidr(String subnetCidr) {
        this.subnetCidr = subnetCidr;
    }

    public List<ClusterPodSubnet> getPodSubnets() {
        return this.podSubnets;
    }

    public void setPodSubnets(List<ClusterPodSubnet> podSubnets) {
        this.podSubnets = podSubnets;
    }

    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public void setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
    }

    public Boolean getNatGatewayEnabled() {
        return this.natGatewayEnabled;
    }

    public void setNatGatewayEnabled(Boolean natGatewayEnabled) {
        this.natGatewayEnabled = natGatewayEnabled;
    }

    public String getClusterSpec() {
        return this.clusterSpec;
    }

    public void setClusterSpec(String clusterSpec) {
        this.clusterSpec = clusterSpec;
    }

    public String getSpecName() {
        return this.specName;
    }

    public void setSpecName(String specName) {
        this.specName = specName;
    }

    public String getClusterStatus() {
        return this.clusterStatus;
    }

    public void setClusterStatus(String clusterStatus) {
        this.clusterStatus = clusterStatus;
    }

    public String getInitVersion() {
        return this.initVersion;
    }

    public void setInitVersion(String initVersion) {
        this.initVersion = initVersion;
    }

    public String getCurrentVersion() {
        return this.currentVersion;
    }

    public void setCurrentVersion(String currentVersion) {
        this.currentVersion = currentVersion;
    }

    public String getContainerNetworkType() {
        return this.containerNetworkType;
    }

    public void setContainerNetworkType(String containerNetworkType) {
        this.containerNetworkType = containerNetworkType;
    }

    public String getServiceCidr() {
        return this.serviceCidr;
    }

    public void setServiceCidr(String serviceCidr) {
        this.serviceCidr = serviceCidr;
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

    public ApiServerEndpoint getApiServerEndpoint() {
        return this.apiServerEndpoint;
    }

    public void setApiServerEndpoint(ApiServerEndpoint apiServerEndpoint) {
        this.apiServerEndpoint = apiServerEndpoint;
    }

    public Integer getNodeCount() {
        return this.nodeCount;
    }

    public void setNodeCount(Integer nodeCount) {
        this.nodeCount = nodeCount;
    }

    public String getTimezone() {
        return this.timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public ResourceGroupInfo getResourceGroup() {
        return this.resourceGroup;
    }

    public void setResourceGroup(ResourceGroupInfo resourceGroup) {
        this.resourceGroup = resourceGroup;
    }

    public Tags getTags() {
        return this.tags;
    }

    public void setTags(Tags tags) {
        this.tags = tags;
    }

    public ClusterRecycleInfo getRecycleInfo() {
        return this.recycleInfo;
    }

    public void setRecycleInfo(ClusterRecycleInfo recycleInfo) {
        this.recycleInfo = recycleInfo;
    }

    public MaintenancePolicyInfo getMaintenancePolicy() {
        return this.maintenancePolicy;
    }

    public void setMaintenancePolicy(MaintenancePolicyInfo maintenancePolicy) {
        this.maintenancePolicy = maintenancePolicy;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

}