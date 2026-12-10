package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 集群任务信息。
 */
public class TaskInfo extends TeaModel {


    /**
     * 任务ID。
     */
    public String taskId;

    /**
     * 任务类型。
     */
    public String taskType;

    /**
     * 任务状态。
     */
    public String taskStatus;

    /**
     * 任务作用对象类型。
     */
    public String targetType;

    /**
     * 任务作用对象ID：集群任务为集群ID，节点池任务为节点池ID，组件任务为组件名。
     */
    public String targetId;

    /**
     * 关联资源的展示名：集群任务为集群名，节点池任务为节点池名，组件任务为组件的展示名（没有展示名时为组件名）。
     * 取不到时为null。
     */
    public String targetName;

    /**
     * 任务发起方。
     */
    public String initiator;

    /**
     * 派生出本任务的父任务ID，如创建集群派生的组件安装任务；否则为null。
     */
    public String parentTaskId;

    /**
     * 当前阶段名。
     */
    public String currentStage;

    /**
     * 任务进度，取值0～100，按已完成的阶段计算：创建集群时控制面阶段占50%，其余阶段平分剩下的50%；其他任务各阶段平分。
     * 任务成功时为100。
     */
    public Integer progress;

    /**
     * 失败时的错误码。
     */
    public String errorCode;

    /**
     * 失败时的错误信息：一句话说明失败原因，取当前语言。
     */
    public String errorMessage;

    /**
     * 失败时云产品返回的错误码与原始信息，仅云产品接口被拒绝时有值；原始信息是云产品默认语言的固定文本，不随请求语言变化。
     * 其余为null。
     */
    public String errorDetail;

    /**
     * 失败时的处理建议：下一步该怎么做，取当前语言。
     * 没有建议时为null。
     */
    public String errorHint;

    /**
     * 失败后建议用户做的动作：`SUBMIT_TICKET` 表示需要提交工单处理；`OPEN_QUOTA_CENTER` 表示配额不足，应前往配额中心提额，`errorActionParam` 为配额 key；`OPEN_RECHARGE` 表示账户余额不足，需要充值。
     * 没有动作时为null。
     */
    public String errorAction;

    /**
     * 动作按钮文案，取当前语言。
     * 没有动作时为null。
     */
    public String errorActionText;

    /**
     * 动作参数：`OPEN_QUOTA_CENTER` 时为配额中心里对应的配额 key，无法对应到具体配额项时为null；其余动作为null。
     */
    public String errorActionParam;

    /**
     * 任务创建时间。
     */
    public String createTime;

    /**
     * 任务最近更新时间。
     */
    public String updateTime;

    /**
     * 任务实际开始执行的时间。
     * 尚未开始时为null。
     */
    public String startTime;

    /**
     * 任务进入终态（成功、部分成功或失败）的时间。
     * 尚未结束时为null。
     */
    public String endTime;

    public String getTaskId() {
        return this.taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskType() {
        return this.taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public String getTaskStatus() {
        return this.taskStatus;
    }

    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
    }

    public String getTargetType() {
        return this.targetType;
    }

    public void setTargetType(String targetType) {
        this.targetType = targetType;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }

    public String getTargetName() {
        return this.targetName;
    }

    public void setTargetName(String targetName) {
        this.targetName = targetName;
    }

    public String getInitiator() {
        return this.initiator;
    }

    public void setInitiator(String initiator) {
        this.initiator = initiator;
    }

    public String getParentTaskId() {
        return this.parentTaskId;
    }

    public void setParentTaskId(String parentTaskId) {
        this.parentTaskId = parentTaskId;
    }

    public String getCurrentStage() {
        return this.currentStage;
    }

    public void setCurrentStage(String currentStage) {
        this.currentStage = currentStage;
    }

    public Integer getProgress() {
        return this.progress;
    }

    public void setProgress(Integer progress) {
        this.progress = progress;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getErrorDetail() {
        return this.errorDetail;
    }

    public void setErrorDetail(String errorDetail) {
        this.errorDetail = errorDetail;
    }

    public String getErrorHint() {
        return this.errorHint;
    }

    public void setErrorHint(String errorHint) {
        this.errorHint = errorHint;
    }

    public String getErrorAction() {
        return this.errorAction;
    }

    public void setErrorAction(String errorAction) {
        this.errorAction = errorAction;
    }

    public String getErrorActionText() {
        return this.errorActionText;
    }

    public void setErrorActionText(String errorActionText) {
        this.errorActionText = errorActionText;
    }

    public String getErrorActionParam() {
        return this.errorActionParam;
    }

    public void setErrorActionParam(String errorActionParam) {
        this.errorActionParam = errorActionParam;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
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