package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


public class ModifyClusterEndpointResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 任务ID，可通过调用 **DescribeClusterTaskDetail** 查询进度。
     * 同一方向的修改进行中时返回该任务。
     */
    public String taskId;

    /**
     * 本次修改期间API Server是否会短暂不可用。
     * 单控制面节点的集群更新证书时为true。
     */
    public Boolean apiServerInterruption;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public Boolean getApiServerInterruption() {
        return this.apiServerInterruption;
    }

    public void setApiServerInterruption(Boolean apiServerInterruption) {
        this.apiServerInterruption = apiServerInterruption;
    }

}