package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class RemoveNodePoolNodesRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 节点池ID。
     * 不传时可跨节点池移除，传入时只允许移除该节点池内的节点。
     */
    public String nodePoolId;

    /**
     * 要移除的节点ID，即 **DescribeClusterNodes** 返回的 `nodeId`。
     * 仅 RUNNING、FAILED 状态的节点可移除，任一节点不满足时整体拒绝。
     */
    public List<String> nodeIds;

    /**
     * 移除前是否先排空节点（驱逐 Pod），默认 true。
     * 传 false 时跳过排空，直接移出并释放节点，不遵守 PodDisruptionBudget，节点上的 Pod 会被直接中断；适用于排空被 PDB 拦住（如节点池只剩一个节点）的场景。
     * 本次移除后集群里没有其他运行中的节点时，无论取值都不排空。
     */
    public Boolean drainNode;

    /**
     * 保证请求幂等性的客户端令牌，由您生成，最长64个字符，只能包含ASCII可打印字符，区分大小写，同一账号下同一接口内唯一。
     * 不传时不做幂等校验。
     * 使用相同的令牌与相同的参数重试时，返回首次成功请求的结果，不会重复执行；令牌相同而参数不同时返回 `INVALID_PARAMETER_CLIENT_TOKEN_REUSED`；首次请求仍在处理中时返回 `OPERATION_DENIED_REQUEST_IN_PROGRESS`，请稍后用同一令牌重试。
     * 只记录成功的请求：请求返回错误后可以用同一令牌重新提交。
     * 令牌至少保留24小时。
     * 受理后异步任务失败时，相同令牌仍返回原结果，需要重新执行时请使用新的令牌。
     */
    public String clientToken;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getNodePoolId() {
        return this.nodePoolId;
    }

    public void setNodePoolId(String nodePoolId) {
        this.nodePoolId = nodePoolId;
    }

    public List<String> getNodeIds() {
        return this.nodeIds;
    }

    public void setNodeIds(List<String> nodeIds) {
        this.nodeIds = nodeIds;
    }

    public Boolean getDrainNode() {
        return this.drainNode;
    }

    public void setDrainNode(Boolean drainNode) {
        this.drainNode = drainNode;
    }

    public String getClientToken() {
        return this.clientToken;
    }

    public void setClientToken(String clientToken) {
        this.clientToken = clientToken;
    }

}