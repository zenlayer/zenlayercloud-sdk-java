package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


public class RevokeClusterPermissionsResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 撤销任务ID；请求的授权全是授权失败（FAILED）的行时，这些行直接删除，没有任务，此时为空。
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