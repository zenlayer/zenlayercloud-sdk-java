package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeClusterTaskDetailRequest extends TeaModel {


    /**
     * 任务ID。
     * 可通过调用 **DescribeClusterTasks** 获取。
     */
    public String taskId;

    public String getTaskId() {
        return this.taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

}