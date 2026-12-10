package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class ModifyNodePoolAttributeRequest extends TeaModel {


    /**
     * 节点池ID。
     */
    public String nodePoolId;

    /**
     * 节点池名称。
     * 1~56个字符，只能包含小写字母、数字和短划线（-），须以字母或数字开头和结尾；同一集群内不能重复。
     * 节点名由它加随机后缀生成，最长 63 个字符。
     * 与其余可修改项至少传一个。
     */
    public String nodePoolName;

    /**
     * 安全组ID。
     * 须存在且属于当前账号，可通过调用 **zec:DescribeSecurityGroups** 获取。
     * 只对修改之后新建的节点生效，存量节点不变；单值（ZEC 主网卡只能关联 1 个安全组）。
     * 与其余可修改项至少传一个。
     */
    public String securityGroupId;

    /**
     * 节点所在子网ID。
     * 须属于集群VPC（子网网段落在集群VPC的网段内），可通过调用 **zec:DescribeSubnets** 获取。
     * 只对修改之后新建的节点生效，存量节点不变；不能改成空，要回到集群子网请传集群子网ID。
     * 与其余可修改项至少传一个。
     */
    public String subnetId;

    /**
     * 节点公网IP配置，整体替换：传了就覆盖原有配置（没填的项取平台默认值），enabled为false时之后的新节点不再分配公网IP，不传不修改。
     * 只对修改之后新建的节点生效，存量节点的公网IP和计费不变。
     * 与其余可修改项至少传一个。
     */
    public NodePoolPublicNetwork publicNetwork;

    /**
     * 容器运行时，当前只支持 containerd。
     * 只对修改之后新建的节点生效，存量节点不变。
     * 与其余可修改项至少传一个。
     */
    public String runtime;

    /**
     * 运行时版本，须是 **DescribeWorkerImages** 返回的 runtimes 里该运行时的版本。
     * 只对修改之后新建的节点生效，存量节点不变。
     * 与其余可修改项至少传一个。
     */
    public String runtimeVersion;

    /**
     * 节点标签，整体替换：传了就覆盖原有标签，传空数组清空，不传不修改。
     * 规则同创建节点池的 kubernetesConfig.labels。
     * 只对修改之后新建的节点生效，存量节点不同步。
     * 与其余可修改项至少传一个。
     */
    public List<NodeLabel> labels;

    /**
     * 节点污点，整体替换：传了就覆盖原有污点，传空数组清空，不传不修改。
     * 只对修改之后新建的节点生效，存量节点不同步。
     * 与其余可修改项至少传一个。
     */
    public List<NodeTaint> taints;

    /**
     * kubelet 自定义参数，整体替换：传了就覆盖原有配置（没填的项取平台默认值），传空对象清空，不传不修改。
     * 只对修改之后新建的节点生效。
     * 与其余可修改项至少传一个。
     */
    public NodePoolKubeletConfig kubeletConfig;

    /**
     * containerd 配置，整体替换：传了就覆盖原有配置，传空对象清空，不传不修改。
     * 只对修改之后新建的节点生效。
     * 与其余可修改项至少传一个。
     */
    public NodePoolContainerdConfig containerdConfig;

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

    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public void setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
    }

    public String getSubnetId() {
        return this.subnetId;
    }

    public void setSubnetId(String subnetId) {
        this.subnetId = subnetId;
    }

    public NodePoolPublicNetwork getPublicNetwork() {
        return this.publicNetwork;
    }

    public void setPublicNetwork(NodePoolPublicNetwork publicNetwork) {
        this.publicNetwork = publicNetwork;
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

    public List<NodeLabel> getLabels() {
        return this.labels;
    }

    public void setLabels(List<NodeLabel> labels) {
        this.labels = labels;
    }

    public List<NodeTaint> getTaints() {
        return this.taints;
    }

    public void setTaints(List<NodeTaint> taints) {
        this.taints = taints;
    }

    public NodePoolKubeletConfig getKubeletConfig() {
        return this.kubeletConfig;
    }

    public void setKubeletConfig(NodePoolKubeletConfig kubeletConfig) {
        this.kubeletConfig = kubeletConfig;
    }

    public NodePoolContainerdConfig getContainerdConfig() {
        return this.containerdConfig;
    }

    public void setContainerdConfig(NodePoolContainerdConfig containerdConfig) {
        this.containerdConfig = containerdConfig;
    }

}