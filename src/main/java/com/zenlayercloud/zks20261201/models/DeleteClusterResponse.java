package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


public class DeleteClusterResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 删除任务ID，可通过调用 **DescribeClusterTaskDetail** 查询进度。
     * 集群已在删除中时返回进行中的删除任务。
     */
    public String taskId;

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

}