package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 授予的一项权限。
 */
public class GrantPermissionItem extends TeaModel {


    /**
     * 命名空间。
     * 为空表示集群级授权，权限覆盖整个集群；不为空则只在该命名空间内生效。
     */
    public String namespace;

    /**
     * 角色ID。
     * 预置角色传 **DescribeClusterRoles** 返回的角色ID；集群里已有的自定义角色传其名称，并同时传 roleKind。
     */
    public String roleId;

    /**
     * 自定义角色在集群里的种类，仅授予自定义角色时传；预置角色不传。
     * ROLE 须同时指定 namespace，且该角色在该命名空间内；选择整个集群（namespace 为空）时只能授予 CLUSTER_ROLE。
     */
    public String roleKind;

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

}