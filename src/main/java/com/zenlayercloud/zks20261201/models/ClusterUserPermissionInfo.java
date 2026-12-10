package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 用户在集群上的一项授权。
 */
public class ClusterUserPermissionInfo extends TeaModel {


    /**
     * 授权ID，撤销授权时使用。
     */
    public String bindingId;

    /**
     * 被授权用户ID。
     */
    public String userId;

    /**
     * 被授权用户的用户名。
     */
    public String userName;

    /**
     * 被授权用户的邮箱。
     */
    public String email;

    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 集群名称；集群已删除时为空。
     */
    public String clusterName;

    /**
     * 命名空间；为空表示集群级授权。
     */
    public String namespace;

    /**
     * 角色ID。
     */
    public String roleId;

    /**
     * 角色种类。
     * 预置角色恒为 CLUSTER_ROLE；ROLE 是集群里已有的命名空间级自定义角色。
     */
    public String roleKind;

    /**
     * 是否集群里已有的自定义角色；预置角色为 false。
     * 重新授权时据此决定是否带 roleKind。
     */
    public Boolean custom;

    /**
     * 角色名称；自定义角色与角色ID相同；预置角色已下线时为空。
     */
    public String roleName;

    /**
     * 授权状态。
     * PENDING：已受理，尚未生效；ACTIVE：已生效；FAILED：授权失败，可重新提交；REVOKING：撤销中，权限不应再被视为有效。
     */
    public String bindingStatus;

    /**
     * 最近一次失败的原因分类，仅失败或撤销未完成时返回，不含底层错误详情。
     */
    public String failCode;

    /**
     * 授权创建时间。
     */
    public String createTime;

    public String getBindingId() {
        return this.bindingId;
    }

    public void setBindingId(String bindingId) {
        this.bindingId = bindingId;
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

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public String getClusterName() {
        return this.clusterName;
    }

    public void setClusterName(String clusterName) {
        this.clusterName = clusterName;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

    public String getRoleId() {
        return this.roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public String getRoleKind() {
        return this.roleKind;
    }

    public void setRoleKind(String roleKind) {
        this.roleKind = roleKind;
    }

    public Boolean getCustom() {
        return this.custom;
    }

    public void setCustom(Boolean custom) {
        this.custom = custom;
    }

    public String getRoleName() {
        return this.roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getBindingStatus() {
        return this.bindingStatus;
    }

    public void setBindingStatus(String bindingStatus) {
        this.bindingStatus = bindingStatus;
    }

    public String getFailCode() {
        return this.failCode;
    }

    public void setFailCode(String failCode) {
        this.failCode = failCode;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

}