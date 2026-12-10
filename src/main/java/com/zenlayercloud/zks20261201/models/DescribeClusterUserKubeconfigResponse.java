package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


public class DescribeClusterUserKubeconfigResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 完整的 kubeconfig 文本，内含客户端证书私钥，请妥善保管。
     */
    public String kubeconfig;

    /**
     * 凭据到期时间。
     */
    public String expireTime;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getKubeconfig() {
        return this.kubeconfig;
    }

    public void setKubeconfig(String kubeconfig) {
        this.kubeconfig = kubeconfig;
    }

    public String getExpireTime() {
        return this.expireTime;
    }

    public void setExpireTime(String expireTime) {
        this.expireTime = expireTime;
    }

}