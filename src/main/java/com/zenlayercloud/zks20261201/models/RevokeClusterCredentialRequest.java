package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class RevokeClusterCredentialRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 凭据ID，可通过调用 **DescribeClusterCredentials** 获取。
     */
    public String credentialId;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getCredentialId() {
        return this.credentialId;
    }

    public void setCredentialId(String credentialId) {
        this.credentialId = credentialId;
    }

}