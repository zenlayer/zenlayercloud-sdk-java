package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 节点信息。
 */
public class NodeInfo extends TeaModel {


    /**
     * 节点ID，移除节点（**RemoveNodePoolNodes**）时使用；与 ZEC 实例ID不同，实例创建前就有。
     */
    public String nodeId;

    /**
     * 节点对应的 ZEC 实例ID；实例尚未创建时为null。
     */
    public String instanceId;

    /**
     * 实例规格；尚未选定时为null。
     */
    public String instanceType;

    /**
     * 可用区ID；尚未选定时为null。
     */
    public String zoneId;

    /**
     * 实例的内网IP；实例尚未创建或查询失败时为null。
     */
    public List<String> ipAddresses;

    /**
     * 所属节点池ID。
     */
    public String nodePoolId;

    /**
     * 所属节点池名称。
     */
    public String nodePoolName;

    /**
     * Kubernetes 中的节点名。
     */
    public String nodeName;

    /**
     * 节点状态。
     * PROVISIONING：实例创建或加入集群中；RUNNING：已加入集群；FAILED：加入失败；DELETING：移出集群或释放实例中。
     */
    public String nodeStatus;

    /**
     * ZEC 实例名称；实例尚未创建或查询失败时为null。
     */
    public String instanceName;

    /**
     * ZEC 实例状态原值；实例已被删除或释放时为 NOT_FOUND；实例尚未创建或查询失败时为null。
     */
    public String instanceStatus;

    /**
     * 实例运行状态，由 instanceStatus 归一化；查询成功但实例已不存在时为 RELEASED。
     * 实例尚未创建、查询失败或处于不归类的中间状态时为null。
     * 节点是否在 Kubernetes 里就绪见 k8sNodeStatus。
     */
    public String instanceState;

    /**
     * 节点在 Kubernetes 里的状态，状态变化后更新；尚未获取到时为null。
     * nodeStatus 为 RUNNING 且该字段为 NOT_READY 表示节点已加入集群但未就绪。
     */
    public String k8sNodeStatus;

    /**
     * k8sNodeStatus 为 NOT_READY 时 Kubernetes Ready 条件的 reason；集群里的 Node 对象已被删除时为 NodeNotFound。
     * 实例关机、在回收站或已释放见 instanceState，不写在这里。
     */
    public String k8sNodeReason;

    /**
     * 最近一次获取到 k8sNodeStatus 的时间，可据此判断状态是否过期；集群不可达期间该时间不会更新。
     */
    public String k8sNodeReportTime;

    /**
     * kubelet 版本，实时查询集群得到，集群不可达时为null。
     */
    public String kubeletVersion;

    /**
     * 节点上未结束的 Pod 数，实时查询集群得到；实例已被删除（instanceStatus 为 NOT_FOUND）或节点失联（k8sNodeReason 为 NodeStatusUnknown）时为null，此时集群里残留的 Pod 没有在运行。
     */
    public Integer podCount;

    /**
     * 节点可运行的最大 Pod 数。
     */
    public Integer maxPods;

    /**
     * 失败时的错误码。
     */
    public String errorCode;

    /**
     * 失败原因与建议的处理方式，按请求语言返回。
     */
    public String errorMessage;

    /**
     * 节点创建时间。
     */
    public String createTime;

    public String getNodeId() {
        return this.nodeId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public String getInstanceType() {
        return this.instanceType;
    }

    public void setInstanceType(String instanceType) {
        this.instanceType = instanceType;
    }

    public String getZoneId() {
        return this.zoneId;
    }

    public void setZoneId(String zoneId) {
        this.zoneId = zoneId;
    }

    public List<String> getIpAddresses() {
        return this.ipAddresses;
    }

    public void setIpAddresses(List<String> ipAddresses) {
        this.ipAddresses = ipAddresses;
    }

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

    public String getNodeName() {
        return this.nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public String getNodeStatus() {
        return this.nodeStatus;
    }

    public void setNodeStatus(String nodeStatus) {
        this.nodeStatus = nodeStatus;
    }

    public String getInstanceName() {
        return this.instanceName;
    }

    public void setInstanceName(String instanceName) {
        this.instanceName = instanceName;
    }

    public String getInstanceStatus() {
        return this.instanceStatus;
    }

    public void setInstanceStatus(String instanceStatus) {
        this.instanceStatus = instanceStatus;
    }

    public String getInstanceState() {
        return this.instanceState;
    }

    public void setInstanceState(String instanceState) {
        this.instanceState = instanceState;
    }

    public String getK8sNodeStatus() {
        return this.k8sNodeStatus;
    }

    public void setK8sNodeStatus(String k8sNodeStatus) {
        this.k8sNodeStatus = k8sNodeStatus;
    }

    public String getK8sNodeReason() {
        return this.k8sNodeReason;
    }

    public void setK8sNodeReason(String k8sNodeReason) {
        this.k8sNodeReason = k8sNodeReason;
    }

    public String getK8sNodeReportTime() {
        return this.k8sNodeReportTime;
    }

    public void setK8sNodeReportTime(String k8sNodeReportTime) {
        this.k8sNodeReportTime = k8sNodeReportTime;
    }

    public String getKubeletVersion() {
        return this.kubeletVersion;
    }

    public void setKubeletVersion(String kubeletVersion) {
        this.kubeletVersion = kubeletVersion;
    }

    public Integer getPodCount() {
        return this.podCount;
    }

    public void setPodCount(Integer podCount) {
        this.podCount = podCount;
    }

    public Integer getMaxPods() {
        return this.maxPods;
    }

    public void setMaxPods(Integer maxPods) {
        this.maxPods = maxPods;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

}