package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 节点的 Kubernetes 配置。
 */
public class NodePoolK8sNodeConfig extends TeaModel {


    /**
     * 节点标签，键不能重复。
     */
    public List<NodeLabel> labels;

    /**
     * 节点污点。
     */
    public List<NodeTaint> taints;

    /**
     * kubelet 结构化参数，只开放受支持的项；未配置的项取平台默认值。
     * 只对之后新建的节点生效。
     */
    public NodePoolKubeletConfig kubeletConfig;

    /**
     * containerd 配置。
     * 只对之后新建的节点生效。
     */
    public NodePoolContainerdConfig containerdConfig;

    /**
     * 节点首次启动时、kubelet 启动前执行的初始化脚本，Base64 编码（标准字母表、不含换行），解码后须为 UTF-8 文本；失败则节点不会加入集群。
     * 解码后不超过 24 KiB（24576 字节），超过时返回参数错误。
     * 脚本与平台生成的节点初始化配置一起作为实例 User Data 下发，合计须小于 64 KiB。
     */
    public String initScript;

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

    public String getInitScript() {
        return this.initScript;
    }

    public void setInitScript(String initScript) {
        this.initScript = initScript;
    }

}