package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeClusterUserKubeconfigRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 访问方式。
     * true：通过内网访问集群；false：通过公网访问集群，集群须已开启 API Server 公网访问。
     */
    public Boolean privateIpAddress;

    /**
     * 临时凭据的有效期，单位：分钟。
     * 目前只支持 10080（7 天）。
     * 不传则获取长期凭据，证书有效期 3 年。
     */
    public Integer temporaryDurationMinutes;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public Boolean getPrivateIpAddress() {
        return this.privateIpAddress;
    }

    public void setPrivateIpAddress(Boolean privateIpAddress) {
        this.privateIpAddress = privateIpAddress;
    }

    public Integer getTemporaryDurationMinutes() {
        return this.temporaryDurationMinutes;
    }

    public void setTemporaryDurationMinutes(Integer temporaryDurationMinutes) {
        this.temporaryDurationMinutes = temporaryDurationMinutes;
    }

}