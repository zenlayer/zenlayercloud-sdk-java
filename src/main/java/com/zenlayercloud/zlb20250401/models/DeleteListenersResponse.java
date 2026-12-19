package com.zenlayercloud.zlb20250401.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DeleteListenersResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 删除失败的监听器详情列表。
     * 若全部删除成功则为空。
     */
    public List<DeleteListenersFailedItem> failedListeners;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<DeleteListenersFailedItem> getFailedListeners() {
        return this.failedListeners;
    }

    public void setFailedListeners(List<DeleteListenersFailedItem> failedListeners) {
        this.failedListeners = failedListeners;
    }

}