package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * API Server访问地址。
 */
public class ApiServerEndpoint extends TeaModel {


    /**
     * 内网访问地址，格式为https://IP:端口。
     * API负载均衡尚未就绪时为null。
     */
    public String intranetEndpoint;

    /**
     * 公网访问地址，格式为https://IP:端口。
     * 未开通公网访问或尚未就绪时为null。
     */
    public String internetEndpoint;

    public String getIntranetEndpoint() {
        return this.intranetEndpoint;
    }

    public void setIntranetEndpoint(String intranetEndpoint) {
        this.intranetEndpoint = intranetEndpoint;
    }

    public String getInternetEndpoint() {
        return this.internetEndpoint;
    }

    public void setInternetEndpoint(String internetEndpoint) {
        this.internetEndpoint = internetEndpoint;
    }

}