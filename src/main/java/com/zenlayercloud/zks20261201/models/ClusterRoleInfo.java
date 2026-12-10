package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 可授予的角色。
 */
public class ClusterRoleInfo extends TeaModel {


    /**
     * 角色ID。
     * 预置角色为平台预置的角色ID；自定义角色是集群里已有的角色名。
     */
    public String roleId;

    /**
     * 角色名称；自定义角色与角色ID相同。
     */
    public String roleName;

    /**
     * 角色说明；自定义角色为空。
     */
    public String description;

    /**
     * 是否为集群里已有的自定义角色。
     */
    public Boolean custom;

    /**
     * 角色在集群里的种类。
     * 预置角色恒为 CLUSTER_ROLE；ROLE 是命名空间级角色，授权时必须指定命名空间。
     */
    public String roleKind;

    /**
     * 命名空间级自定义角色所在的命名空间。
     */
    public String namespace;

    public String getRoleId() {
        return this.roleId;
    }

    public void setRoleId(String roleId) {
        this.roleId = roleId;
    }

    public String getRoleName() {
        return this.roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getCustom() {
        return this.custom;
    }

    public void setCustom(Boolean custom) {
        this.custom = custom;
    }

    public String getRoleKind() {
        return this.roleKind;
    }

    public void setRoleKind(String roleKind) {
        this.roleKind = roleKind;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public void setNamespace(String namespace) {
        this.namespace = namespace;
    }

}