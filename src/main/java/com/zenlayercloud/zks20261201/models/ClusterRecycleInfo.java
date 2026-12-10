package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 集群的回收站信息。
 */
public class ClusterRecycleInfo extends TeaModel {


    /**
     * 回收站状态。
     */
    public String status;

    /**
     * 计划释放时间。
     * 状态为WAIT时，到达该时间后集群被释放。
     */
    public String recycleTime;

    /**
     * 进入、恢复或释放是否正在处理中。
     */
    public Boolean processing;

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRecycleTime() {
        return this.recycleTime;
    }

    public void setRecycleTime(String recycleTime) {
        this.recycleTime = recycleTime;
    }

    public Boolean getProcessing() {
        return this.processing;
    }

    public void setProcessing(Boolean processing) {
        this.processing = processing;
    }

}