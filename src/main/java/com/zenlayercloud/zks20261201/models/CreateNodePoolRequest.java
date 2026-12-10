package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class CreateNodePoolRequest extends TeaModel {


    /**
     * 集群ID。
     * 集群须处于 RUNNING 状态。
     */
    public String clusterId;

    /**
     * 节点池名称。
     * 1~56个字符，只能包含小写字母、数字和短划线（-），须以字母或数字开头和结尾；同一集群内不能重复。
     * 节点名由它加随机后缀生成，最长 63 个字符。
     */
    public String nodePoolName;

    /**
     * 可用区ID，须属于集群所在节点。
     * 可通过调用 **zec:DescribeZones** 获取。
     * 当前只支持一个可用区。
     */
    public List<String> zoneIds;

    /**
     * 实例规格，当前只支持一个规格。
     * 可通过调用 **zec:DescribeZoneInstanceConfigInfos** 获取。
     */
    public List<String> instanceTypes;

    /**
     * 节点镜像ID。
     * imageSource 为 OFFICIAL 时，须是已发布且与集群当前 Kubernetes 版本匹配的系统镜像，可通过调用 **DescribeWorkerImages** 获取；为 CUSTOM 时，是自己在 ZEC 制作的自定义镜像ID，可通过调用 **zec:DescribeCustomImages** 获取，须可用、已复制到集群所在节点，且系统为 Ubuntu。
     */
    public String imageId;

    /**
     * 节点镜像来源。
     * 不传时为 OFFICIAL。
     * 创建后不能修改。
     */
    public String imageSource;

    /**
     * 容器运行时，当前只支持 containerd，不传时为 containerd。
     * 可通过调用 **DescribeWorkerImages** 的 runtimes 查询。
     */
    public String runtime;

    /**
     * 运行时版本，须是 **DescribeWorkerImages** 返回的 runtimes 里该运行时的版本。
     * 不传时使用集群当前版本的默认版本。
     * 节点池创建后可通过 ModifyNodePoolAttribute 修改，只对之后新建的节点生效。
     */
    public String runtimeVersion;

    /**
     * 节点所在子网ID，须属于集群VPC。
     * 不传时使用集群创建时系统建的子网。
     */
    public String subnetId;

    /**
     * 安全组ID，只支持一个。
     * 不传时使用集群的安全组。
     */
    public String securityGroupId;

    /**
     * 节点的公网IP配置。
     * 不传或enabled为false时节点不分配公网IP，通过集群NAT网关访问公网。
     * 只支持新建公网IP，随节点创建、随节点释放；每个节点一个。
     */
    public NodePoolPublicNetwork publicNetwork;

    /**
     * 系统盘。
     * 不传时由 ZEC 取镜像要求的最小值；传了 diskSize 时不得小于所选镜像的 minSystemDiskSize。
     */
    public DiskSpec systemDisk;

    /**
     * 数据盘，可多块。
     * 运行时盘（runtimeDisk）至多一块；运行时盘与需挂载的业务盘按大小在节点上识别，大小必须唯一，裸盘（format=false）之间可以重复。
     */
    public List<DiskSpec> dataDisks;

    /**
     * 登录密钥对ID，须存在且属于当前账号。
     * 与 password 二选一。
     */
    public String keyPairId;

    /**
     * 登录密码，规则同 ZEC 实例密码：8~16位，必须同时包含字母（a-z、A-Z）、数字（0-9）和特殊字符，特殊字符仅支持 `~!@$^*-_=+|;:,.?，不符合时返回 INVALID_NODE_POOL_CONFIG。
     * 与 keyPairId 二选一。
     * 密码加密保存，扩容节点时使用，不会在任何接口中返回。
     */
    public String password;

    /**
     * 初始节点数，大于0时同时创建扩容任务。
     */
    public Integer desiredSize;

    /**
     * 节点的 Kubernetes 配置：标签、污点、kubelet 与 containerd 配置和初始化脚本。
     */
    public NodePoolK8sNodeConfig kubernetesConfig;

    /**
     * 透传到节点实例的标签。
     */
    public List<NodePoolTag> tags;

    /**
     * 市场营销的相关选项（促销码、POC代金券）。
     * 创建节点池时传给在您账号下新建的节点实例的订单。
     * 促销码无效时不报错，只是不享受优惠；usePocVoucher 为 true 而账号没有可用的 POC 代金券时，对应节点创建失败。
     */
    public MarketingInfo marketingOptions;

    /**
     * 保证请求幂等性的客户端令牌，由您生成，最长64个字符，只能包含ASCII可打印字符，区分大小写，同一账号下同一接口内唯一。
     * 不传时不做幂等校验。
     * 使用相同的令牌与相同的参数重试时，返回首次成功请求的结果，不会重复执行；令牌相同而参数不同时返回 `INVALID_PARAMETER_CLIENT_TOKEN_REUSED`；首次请求仍在处理中时返回 `OPERATION_DENIED_REQUEST_IN_PROGRESS`，请稍后用同一令牌重试。
     * 只记录成功的请求：请求返回错误后可以用同一令牌重新提交。
     * 令牌至少保留24小时。
     * 受理后异步任务失败时，相同令牌仍返回原结果，需要重新执行时请使用新的令牌。
     * 登录密码不参与参数比对。
     */
    public String clientToken;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getNodePoolName() {
        return this.nodePoolName;
    }

    public void setNodePoolName(String nodePoolName) {
        this.nodePoolName = nodePoolName;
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

    public String getKeyPairId() {
        return this.keyPairId;
    }

    public void setKeyPairId(String keyPairId) {
        this.keyPairId = keyPairId;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getDesiredSize() {
        return this.desiredSize;
    }

    public void setDesiredSize(Integer desiredSize) {
        this.desiredSize = desiredSize;
    }

    public NodePoolK8sNodeConfig getKubernetesConfig() {
        return this.kubernetesConfig;
    }

    public void setKubernetesConfig(NodePoolK8sNodeConfig kubernetesConfig) {
        this.kubernetesConfig = kubernetesConfig;
    }

    public List<NodePoolTag> getTags() {
        return this.tags;
    }

    public void setTags(List<NodePoolTag> tags) {
        this.tags = tags;
    }

    public MarketingInfo getMarketingOptions() {
        return this.marketingOptions;
    }

    public void setMarketingOptions(MarketingInfo marketingOptions) {
        this.marketingOptions = marketingOptions;
    }

    public String getClientToken() {
        return this.clientToken;
    }

    public void setClientToken(String clientToken) {
        this.clientToken = clientToken;
    }

}