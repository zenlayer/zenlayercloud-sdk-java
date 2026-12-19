package com.zenlayercloud.zlb20250401.models;

import com.aliyun.tea.TeaModel;


/**
 * 批量删除负载均衡监听器中单个失败项的详情。
 */
public class DeleteListenersFailedItem extends TeaModel {


    /**
     * 删除失败的监听器ID。
     */
    public String listenerId;

    /**
     * 错误码。
     */
    public String errorCode;

    /**
     * 错误消息。
     */
    public String errorMsg;

    public String getListenerId() {
        return this.listenerId;
    }

    public void setListenerId(String listenerId) {
        this.listenerId = listenerId;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

}