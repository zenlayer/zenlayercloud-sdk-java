package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 节点池信息。
 */
public class NodePoolInfo extends TeaModel {


    /**
     * 节点池ID。
     */
    public String nodePoolId;

    /**
     * 节点池名称。
     */
    public String nodePoolName;

    /**
     * 所属集群ID。
     */
    public String clusterId;

    /**
     * 节点池状态。
     * ACTIVE：可用；SCALING：扩容中；UPDATING：有节点正在移除；DELETING：删除中；FAILED：创建失败或删除未完成，可以删除，也可以增加、移除节点；移除失败节点的任务结束后回到 ACTIVE。
     */
    public String nodePoolStatus;

    /**
     * 可用区ID。
     */
    public List<String> zoneIds;

    /**
     * 实例规格。
     */
    public List<String> instanceTypes;

    /**
     * 节点镜像ID；早期创建的节点池为null。
     */
    public String imageId;

    /**
     * 节点镜像来源。
     * 早期创建的节点池为OFFICIAL。
     */
    public String imageSource;

    /**
     * 节点镜像展示名称；镜像已下线时为null；自定义镜像（imageSource为CUSTOM）时是ZEC里的镜像名称，镜像已被删除或暂时无法获取时为null。
     */
    public String imageName;

    /**
     * 节点所在子网ID。
     */
    public String subnetId;

    /**
     * 安全组ID。
     */
    public String securityGroupId;

    /**
     * 节点公网IP配置；未给节点分配公网IP时为null。
     */
    public NodePoolPublicNetwork publicNetwork;

    /**
     * 系统盘。
     */
    public DiskSpec systemDisk;

    /**
     * 数据盘。
     */
    public List<DiskSpec> dataDisks;

    /**
     * 登录方式。
     */
    public String loginType;

    /**
     * 登录密钥对ID，登录方式为 KEY_PAIR 时返回。
     * 密码不会返回。
     */
    public String keyPairId;

    /**
     * 节点的 Kubernetes 配置。
     */
    public NodePoolK8sNodeConfig kubernetesConfig;

    /**
     * 容器运行时，当前只有 containerd。
     */
    public String runtime;

    /**
     * 节点池使用的运行时版本；没固定版本时返回集群当前版本里该运行时的默认版本（见 **DescribeWorkerImages** 的 runtimes），该版本没登记运行时清单时为null。
     */
    public String runtimeVersion;

    /**
     * 实例标签。
     */
    public List<NodePoolTag> tags;

    /**
     * 期望节点数。
     */
    public Integer desiredSize;

    /**
     * 节点总数，含加入中、运行中、加入失败和删除中的节点，不含已释放的。
     */
    public Integer totalNodeCount;

    /**
     * 已加入集群的节点数（RUNNING）。
     */
    public Integer readyNodeCount;

    /**
     * 加入失败、尚未移除的节点数（FAILED）。
     * 大于 0 表示有节点没有建成，desiredSize 仍包含这些节点；在节点列表查看失败原因，移除失败节点后再扩容。
     */
    public Integer failedNodeCount;

    /**
     * 节点池创建时间。
     */
    public String createTime;

    public String getNodePoolId() {
        return this.nodePoolId;
    }

    public void setNodePoolId(String nodePoolId) {
        this.nodePoolId = nodePoolId;
    }

    public String getNodePoolName() {
        return this.nodePoolName;
    }

    public void setNodePoolName(String nodePoolName) {
        this.nodePoolName = nodePoolName;
    }

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getNodePoolStatus() {
        return this.nodePoolStatus;
    }

    public void setNodePoolStatus(String nodePoolStatus) {
        this.nodePoolStatus = nodePoolStatus;
    }

    public List<String> getZoneIds() {
        return this.zoneIds;
    }

    public void setZoneIds(List<String> zoneIds) {
        this.zoneIds = zoneIds;
    }

    public List<String> getInstanceTypes() {
        return this.instanceTypes;
    }

    public void setInstanceTypes(List<String> instanceTypes) {
        this.instanceTypes = instanceTypes;
    }

    public String getImageId() {
        return this.imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public String getImageSource() {
        return this.imageSource;
    }

    public void setImageSource(String imageSource) {
        this.imageSource = imageSource;
    }

    public String getImageName() {
        return this.imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public String getSubnetId() {
        return this.subnetId;
    }

    public void setSubnetId(String subnetId) {
        this.subnetId = subnetId;
    }

    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public void setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
    }

    public NodePoolPublicNetwork getPublicNetwork() {
        return this.publicNetwork;
    }

    public void setPublicNetwork(NodePoolPublicNetwork publicNetwork) {
        this.publicNetwork = publicNetwork;
    }

    public DiskSpec getSystemDisk() {
        return this.systemDisk;
    }

    public void setSystemDisk(DiskSpec systemDisk) {
        this.systemDisk = systemDisk;
    }

    public List<DiskSpec> getDataDisks() {
        return this.dataDisks;
    }

    public void setDataDisks(List<DiskSpec> dataDisks) {
        this.dataDisks = dataDisks;
    }

    public String getLoginType() {
        return this.loginType;
    }

    public void setLoginType(String loginType) {
        this.loginType = loginType;
    }

    public String getKeyPairId() {
        return this.keyPairId;
    }

    public void setKeyPairId(String keyPairId) {
        this.keyPairId = keyPairId;
    }

    public NodePoolK8sNodeConfig getKubernetesConfig() {
        return this.kubernetesConfig;
    }

    public void setKubernetesConfig(NodePoolK8sNodeConfig kubernetesConfig) {
        this.kubernetesConfig = kubernetesConfig;
    }

    public String getRuntime() {
        return this.runtime;
    }

    public void setRuntime(String runtime) {
        this.runtime = runtime;
    }

    public String getRuntimeVersion() {
        return this.runtimeVersion;
    }

    public void setRuntimeVersion(String runtimeVersion) {
        this.runtimeVersion = runtimeVersion;
    }

    public List<NodePoolTag> getTags() {
        return this.tags;
    }

    public void setTags(List<NodePoolTag> tags) {
        this.tags = tags;
    }

    public Integer getDesiredSize() {
        return this.desiredSize;
    }

    public void setDesiredSize(Integer desiredSize) {
        this.desiredSize = desiredSize;
    }

    public Integer getTotalNodeCount() {
        return this.totalNodeCount;
    }

    public void setTotalNodeCount(Integer totalNodeCount) {
        this.totalNodeCount = totalNodeCount;
    }

    public Integer getReadyNodeCount() {
        return this.readyNodeCount;
    }

    public void setReadyNodeCount(Integer readyNodeCount) {
        this.readyNodeCount = readyNodeCount;
    }

    public Integer getFailedNodeCount() {
        return this.failedNodeCount;
    }

    public void setFailedNodeCount(Integer failedNodeCount) {
        this.failedNodeCount = failedNodeCount;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

}