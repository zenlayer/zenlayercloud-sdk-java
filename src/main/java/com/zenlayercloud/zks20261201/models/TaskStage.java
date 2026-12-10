package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 集群任务的阶段。
 */
public class TaskStage extends TeaModel {


    /**
     * 阶段名，如CreateNetwork、CreateApiEndpoint、CreateControlPlane、ConfigureCluster。
     */
    public String stageName;

    /**
     * 阶段状态。
     */
    public String stageStatus;

    /**
     * 阶段失败时的错误信息。
     */
    public String message;

    /**
     * 阶段产出，如CreateNetwork产出的vpcId、subnetId、securityGroupId。
     * 阶段未完成时为null。
     */
    public List<TaskStageOutput> outputs;

    /**
     * 阶段开始时间。
     * 未开始时为null。
     */
    public String startTime;

    /**
     * 阶段结束时间。
     * 未结束时为null。
     */
    public String endTime;

    public String getStageName() {
        return this.stageName;
    }

    public void setStageName(String stageName) {
        this.stageName = stageName;
    }

    public String getStageStatus() {
        return this.stageStatus;
    }

    public void setStageStatus(String stageStatus) {
        this.stageStatus = stageStatus;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<TaskStageOutput> getOutputs() {
        return this.outputs;
    }

    public void setOutputs(List<TaskStageOutput> outputs) {
        this.outputs = outputs;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

}