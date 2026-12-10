package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


public class GrantClusterPermissionsResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 授权任务ID。
     * 所请求的权限都已生效或正在受理时没有需要执行的授权，此时为空。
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