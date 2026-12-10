package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class UninstallClusterAddonsResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 每个组件的卸载任务ID，顺序与请求中的addonNames一致。
     * 可通过调用 **DescribeClusterTaskDetail** 查询进度。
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