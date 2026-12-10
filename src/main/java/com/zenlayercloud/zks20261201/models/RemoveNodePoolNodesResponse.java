package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class RemoveNodePoolNodesResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 任务ID列表，每个涉及的节点池一个任务，可通过调用 **DescribeClusterTaskDetail** 查询进度。
     */
    public List<String> taskIds;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<String> getTaskIds() {
        return this.taskIds;
    }

    public void setTaskIds(List<String> taskIds) {
        this.taskIds = taskIds;
    }

}