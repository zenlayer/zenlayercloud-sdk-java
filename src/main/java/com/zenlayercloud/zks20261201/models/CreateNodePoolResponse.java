package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


public class CreateNodePoolResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 节点池ID。
     */
    public String nodePoolId;

    /**
     * 任务ID，可通过调用 **DescribeClusterTaskDetail** 查询进度。
     * 初始节点数为0时没有任务，为null。
     */
    public String taskId;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getNodePoolId() {
        return this.nodePoolId;
    }

    public void setNodePoolId(String nodePoolId) {
        this.nodePoolId = nodePoolId;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

}