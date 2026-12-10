package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DescribeClusterTasksRequest extends TeaModel {


    /**
     * 集群ID列表，最多100个，查询这些集群的任务。
     */
    public List<String> clusterIds;

    /**
     * 根据任务ID列表过滤。
     */
    public List<String> taskIds;

    /**
     * 根据任务类型过滤，满足任一即可。
     */
    public List<String> taskTypes;

    /**
     * 根据任务状态过滤。
     */
    public String taskStatus;

    /**
     * 根据任务作用对象的ID过滤（集群ID、节点池ID或组件名，与返回的targetId对应），满足任一即可。
     */
    public List<String> targetIds;

    /**
     * 根据任务作用对象的名称或ID过滤，名称或ID包含所填内容即可命中。
     * 名称与返回的targetName对应，ID与返回的targetId对应；忽略大小写和首尾空格。
     * 与targetIds同时传时需同时满足。
     */
    public String targetName;

    /**
     * 根据任务创建时间过滤的起始时间（含），UTC。
     */
    public String startTime;

    /**
     * 根据任务创建时间过滤的结束时间（含），UTC。
     * 不得早于startTime。
     */
    public String endTime;

    /**
     * 返回的分页大小。
     * 默认为 20，最大为 100。
     */
    public Integer pageSize;

    /**
     * 返回的分页数。
     * 默认为 1，最大为 1000000。
     */
    public Integer pageNum;

    public List<String> getClusterIds() {
        return this.clusterIds;
    }

    public void setClusterIds(List<String> clusterIds) {
        this.clusterIds = clusterIds;
    }

    public List<String> getTaskIds() {
        return this.taskIds;
    }

    public void setTaskIds(List<String> taskIds) {
        this.taskIds = taskIds;
    }

    public List<String> getTaskTypes() {
        return this.taskTypes;
    }

    public void setTaskTypes(List<String> taskTypes) {
        this.taskTypes = taskTypes;
    }

    public String getTaskStatus() {
        return this.taskStatus;
    }

    public void setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
    }

    public List<String> getTargetIds() {
        return this.targetIds;
    }

    public void setTargetIds(List<String> targetIds) {
        this.targetIds = targetIds;
    }

    public String getTargetName() {
        return this.targetName;
    }

    public void setTargetName(String targetName) {
        this.targetName = targetName;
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

    public Integer getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNum() {
        return this.pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

}