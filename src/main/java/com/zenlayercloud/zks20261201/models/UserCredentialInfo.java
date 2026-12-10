package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 集群访问凭据。
 */
public class UserCredentialInfo extends TeaModel {


    /**
     * 凭据ID。
     */
    public String credentialId;

    /**
     * 凭据所属用户ID。
     */
    public String userId;

    /**
     * 凭据所属用户名。
     * 暂时无法获取时为空。
     */
    public String userName;

    /**
     * 凭据所属用户邮箱。
     * 暂时无法获取时为空。
     */
    public String email;

    /**
     * 凭据状态。
     * ACTIVE：有效；EXPIRED：已过期；REVOKED：已吊销。
     */
    public String status;

    /**
     * 凭据类型。
     * LONG：长期凭据；SHORT：7 天临时凭据。
     */
    public String credentialMode;

    /**
     * 访问方式。
     * INTERNAL：内网；PUBLIC：公网。
     */
    public String endpointType;

    /**
     * 创建时间。
     */
    public String createTime;

    /**
     * 到期时间。
     */
    public String expireTime;

    public String getCredentialId() {
        return this.credentialId;
    }

    public void setCredentialId(String credentialId) {
        this.credentialId = credentialId;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCredentialMode() {
        return this.credentialMode;
    }

    public void setCredentialMode(String credentialMode) {
        this.credentialMode = credentialMode;
    }

    public String getEndpointType() {
        return this.endpointType;
    }

    public void setEndpointType(String endpointType) {
        this.endpointType = endpointType;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getExpireTime() {
        return this.expireTime;
    }

    public void setExpireTime(String expireTime) {
        this.expireTime = expireTime;
    }

}