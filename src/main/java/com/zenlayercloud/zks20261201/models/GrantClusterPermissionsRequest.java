package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class GrantClusterPermissionsRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 被授权用户ID。
     * 同一用户不能重复指定。
     */
    public List<String> userIds;

    /**
     * 授予的权限，每个用户都会获得这里列出的全部权限。
     * 同一命名空间与角色不能重复指定。
     */
    public List<GrantPermissionItem> permissions;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public List<String> getUserIds() {
        return this.userIds;
    }

    public void setUserIds(List<String> userIds) {
        this.userIds = userIds;
    }

    public List<GrantPermissionItem> getPermissions() {
        return this.permissions;
    }

    public void setPermissions(List<GrantPermissionItem> permissions) {
        this.permissions = permissions;
    }

}