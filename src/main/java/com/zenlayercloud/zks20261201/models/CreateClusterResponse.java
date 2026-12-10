package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


public class CreateClusterResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 集群ID。
     * dryRun为true时为null。
     */
    public String clusterId;

    /**
     * 创建任务ID，可通过调用 **DescribeClusterTaskDetail** 查询进度。
     * dryRun为true时为null。
     */
    public String taskId;

    /**
     * 订单编号（后付费）。
     * dryRun时为null。
     */
    public String orderNumber;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getOrderNumber() {
        return this.orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

}