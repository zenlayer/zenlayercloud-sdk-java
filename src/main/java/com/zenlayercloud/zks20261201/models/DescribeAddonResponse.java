package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

public class DescribeAddonResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 组件信息。
     * version为查询的版本；未指定版本时为可用的最新版本。
     */
    public AddonInfo addon;

    /**
     * 可升级到的更新版本。
     * 查询的版本已是最新时为空。
     */
    public List<AddonNewerVersion> newerVersions;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public AddonInfo getAddon() {
        return this.addon;
    }

    public void setAddon(AddonInfo addon) {
        this.addon = addon;
    }

    public List<AddonNewerVersion> getNewerVersions() {
        return this.newerVersions;
    }

    public void setNewerVersions(List<AddonNewerVersion> newerVersions) {
        this.newerVersions = newerVersions;
    }

}