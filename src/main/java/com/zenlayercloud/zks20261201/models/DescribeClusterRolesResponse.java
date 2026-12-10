package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeClusterRolesResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 可授予的角色：预置角色在前，其后是集群里已有的自定义角色。
     */
    public List<ClusterRoleInfo> roles;

    /**
     * 自定义角色是否查询成功。
     * 集群暂时连不上时为 false，此时 roles 只含预置角色。
     */
    public Boolean customRolesAvailable;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<ClusterRoleInfo> getRoles() {
        return this.roles;
    }

    public void setRoles(List<ClusterRoleInfo> roles) {
        this.roles = roles;
    }

    public Boolean getCustomRolesAvailable() {
        return this.customRolesAvailable;
    }

    public void setCustomRolesAvailable(Boolean customRolesAvailable) {
        this.customRolesAvailable = customRolesAvailable;
    }

}