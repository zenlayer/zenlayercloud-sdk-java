package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 合作伙伴数据中心端口的交付与计费信息。
 */
public class PartnerDcPortInfo extends TeaModel {


    /**
     * 交付该端口的合作伙伴。
     */
    public String partner;

    /**
     * 交付状态。
     */
    public String status;

    /**
     * 合作伙伴出具 LOA 的时间。
     * LOA 未出具时为空。
     */
    public String loaIssuedTime;

    /**
     * 免费对接期截止时间。
     * 端口在此之前 Up 则从 Up 时开始计费，否则从此时开始计费。
     * LOA 未出具时为空。
     */
    public String freePeriodEndTime;

    /**
     * 计费开始时间。
     * 尚未开始计费时为空。
     */
    public String billBeginTime;

    /**
     * 开始计费的原因。
     * 尚未开始计费时为空。
     */
    public String billBeginReason;

    public String getPartner() {
        return this.partner;
    }

    public void setPartner(String partner) {
        this.partner = partner;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLoaIssuedTime() {
        return this.loaIssuedTime;
    }

    public void setLoaIssuedTime(String loaIssuedTime) {
        this.loaIssuedTime = loaIssuedTime;
    }

    public String getFreePeriodEndTime() {
        return this.freePeriodEndTime;
    }

    public void setFreePeriodEndTime(String freePeriodEndTime) {
        this.freePeriodEndTime = freePeriodEndTime;
    }

    public String getBillBeginTime() {
        return this.billBeginTime;
    }

    public void setBillBeginTime(String billBeginTime) {
        this.billBeginTime = billBeginTime;
    }

    public String getBillBeginReason() {
        return this.billBeginReason;
    }

    public void setBillBeginReason(String billBeginReason) {
        this.billBeginReason = billBeginReason;
    }

}