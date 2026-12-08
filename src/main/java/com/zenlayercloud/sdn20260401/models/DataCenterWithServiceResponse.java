package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 带服务类型信息的数据中心详情。
 */
public class DataCenterWithServiceResponse extends TeaModel {


    /**
     * 数据中心 ID。
     */
    public String dcId;

    /**
     * 数据中心名称。
     */
    public String dcName;

    /**
     * 数据中心地址。
     */
    public String dcAddress;

    /**
     * 所在城市名称。
     */
    public String cityName;

    /**
     * 所在国家名称。
     */
    public String countryName;

    /**
     * 所在大区名称。
     */
    public String areaName;

    /**
     * 纬度。
     */
    public Double latitude;

    /**
     * 经度。
     */
    public Double longitude;

    /**
     * 公有云区域 ID。
     */
    public String cloudRegionId;

    /**
     * 支持的服务类型集合。
     */
    public List<String> serviceTypes;

    /**
     * 数据中心类型。
     * 可能的值：<br/>ZENLAYER：Zenlayer 数据中心。
     * <br/>EXTENDED：扩展数据中心。
     * <br/>PARTNER：合作伙伴数据中心。
     * <br/>THIRD_PARTY：其它第三方数据中心。
     */
    public String dcType;

    /**
     * 数据中心所属合作伙伴。
     * Zenlayer 数据中心为 Zenlayer。
     */
    public String partner;

    public String getDcId() {
        return this.dcId;
    }

    public void setDcId(String dcId) {
        this.dcId = dcId;
    }

    public String getDcName() {
        return this.dcName;
    }

    public void setDcName(String dcName) {
        this.dcName = dcName;
    }

    public String getDcAddress() {
        return this.dcAddress;
    }

    public void setDcAddress(String dcAddress) {
        this.dcAddress = dcAddress;
    }

    public String getCityName() {
        return this.cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getCountryName() {
        return this.countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getAreaName() {
        return this.areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getCloudRegionId() {
        return this.cloudRegionId;
    }

    public void setCloudRegionId(String cloudRegionId) {
        this.cloudRegionId = cloudRegionId;
    }

    public List<String> getServiceTypes() {
        return this.serviceTypes;
    }

    public void setServiceTypes(List<String> serviceTypes) {
        this.serviceTypes = serviceTypes;
    }

    public String getDcType() {
        return this.dcType;
    }

    public void setDcType(String dcType) {
        this.dcType = dcType;
    }

    public String getPartner() {
        return this.partner;
    }

    public void setPartner(String partner) {
        this.partner = partner;
    }

}