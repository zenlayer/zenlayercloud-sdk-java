package com.zenlayercloud.zec20250901.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class WithdrawIpv6CidrAdvertisementRequest extends TeaModel {


    /**
     * 要撤销宣告的IPv6 CIDR地址块ID。
     * 可通过调用 **DescribeIpv6Cidrs** 获取。
     */
    public String cidrId;

    public String getCidrId() {
        return this.cidrId;
    }

    public void setCidrId(String cidrId) {
        this.cidrId = cidrId;
    }

}