package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 镜像加速地址。
 */
public class Mirror extends TeaModel {


    /**
     * 镜像加速地址，https://host[:port][/path]。
     * 路径各段不能为空、不能是 . 或 ..，不能带查询串、片段和结尾斜杠；不带路径时 containerd 自动补 /v2，路径以 /v2 结尾时也不再补。
     */
    public String url;

    /**
     * 是否使用 containerd 的 override_path，默认 false。
     * 为 true 时镜像地址里的路径原样当作 API 根，containerd 不再在路径后补 /v2（如 Harbor 代理项目 https://harbor.example.com/v2/proxy，请求 /v2/proxy/library/nginx/manifests/...）。
     * 地址带路径且不以 /v2 结尾时必须为 true，否则受理时返回 INVALID_NODE_POOL_CONFIG；路径以 /v2 结尾时开不开都行；不带路径时不能为 true，否则受理时返回 INVALID_NODE_POOL_CONFIG。
     */
    public Boolean overridePath;

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Boolean getOverridePath() {
        return this.overridePath;
    }

    public void setOverridePath(Boolean overridePath) {
        this.overridePath = overridePath;
    }

}