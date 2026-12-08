package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 合作伙伴数据中心端口接入专线时使用的合作对接点。
 */
public class PartnerDcNni extends TeaModel {


    /**
     * 合作对接点所在的数据中心 ID。
     */
    public String zenDc;

    /**
     * 合作对接点的可用区。
     */
    public String availabilityZone;

    public String getZenDc() {
        return this.zenDc;
    }

    public void setZenDc(String zenDc) {
        this.zenDc = zenDc;
    }

    public String getAvailabilityZone() {
        return this.availabilityZone;
    }

    public void setAvailabilityZone(String availabilityZone) {
        this.availabilityZone = availabilityZone;
    }

}