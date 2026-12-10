package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 在集群上有授权的用户。
 */
public class AuthorizedUserInfo extends TeaModel {


    /**
     * 用户ID。
     */
    public String userId;

    /**
     * 用户名。
     */
    public String userName;

    /**
     * 用户邮箱。
     */
    public String email;

    /**
     * 该用户的授权数量，含尚未生效、失败和撤销中的；创建集群时自动授予的不计。
     */
    public Integer permissionCount;

    /**
     * 该用户有授权的集群数量。
     */
    public Integer clusterCount;

    /**
     * 最近一次授权的创建时间。
     */
    public String lastGrantTime;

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

    public Integer getPermissionCount() {
        return this.permissionCount;
    }

    public void setPermissionCount(Integer permissionCount) {
        this.permissionCount = permissionCount;
    }

    public Integer getClusterCount() {
        return this.clusterCount;
    }

    public void setClusterCount(Integer clusterCount) {
        this.clusterCount = clusterCount;
    }

    public String getLastGrantTime() {
        return this.lastGrantTime;
    }

    public void setLastGrantTime(String lastGrantTime) {
        this.lastGrantTime = lastGrantTime;
    }

}