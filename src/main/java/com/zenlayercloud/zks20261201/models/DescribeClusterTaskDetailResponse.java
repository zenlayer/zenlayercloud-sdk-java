package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeClusterTaskDetailResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 任务信息。
     */
    public TaskInfo task;

    /**
     * 任务的入参快照（JSON字符串），只含用户请求的参数（如创建集群时的请求参数，含系统补齐的默认值），不含平台内部参数与敏感数据。
     * 内容随任务类型不同；没有可公开参数的任务为null。
     */
    public String parameters;

    /**
     * 按执行顺序返回的全部阶段（含未开始的阶段）。
     */
    public List<TaskStage> stages;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public TaskInfo getTask() {
        return this.task;
    }

    public void setTask(TaskInfo task) {
        this.task = task;
    }

    public String getParameters() {
        return this.parameters;
    }

    public void setParameters(String parameters) {
        this.parameters = parameters;
    }

    public List<TaskStage> getStages() {
        return this.stages;
    }

    public void setStages(List<TaskStage> stages) {
        this.stages = stages;
    }

}