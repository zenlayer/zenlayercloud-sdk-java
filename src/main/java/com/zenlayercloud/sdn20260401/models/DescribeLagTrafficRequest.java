package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class DescribeLagTrafficRequest extends TeaModel {


    /**
     * LAG ID。
     */
    public String lagId;

    /**
     * 查询开始时间。
     * ISO8601 标准 UTC 格式：YYYY-MM-DDThh:mm:ssZ。
     */
    public String startTime;

    /**
     * 查询结束时间。
     * ISO8601 标准 UTC 格式：YYYY-MM-DDThh:mm:ssZ。
     */
    public String endTime;

    /**
     * 数据采样周期。
     * 单位为秒。
     */
    public Integer period;

    /**
     * 采样周期内流量数据的统计方式。
     */
    public String statistic;

    public String getLagId() {
        return this.lagId;
    }

    public void setLagId(String lagId) {
        this.lagId = lagId;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public Integer getPeriod() {
        return this.period;
    }

    public void setPeriod(Integer period) {
        this.period = period;
    }

    public String getStatistic() {
        return this.statistic;
    }

    public void setStatistic(String statistic) {
        this.statistic = statistic;
    }

}