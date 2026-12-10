package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 集群管理费上生效的优惠。
 */
public class ClusterPriceDiscount extends TeaModel {


    /**
     * 优惠名称。
     */
    public String discountName;

    /**
     * 优惠力度，含义随优惠类型而定（如折扣比例）。
     */
    public Double strength;

    /**
     * 优惠抵扣的金额。
     * 不是金额抵扣类优惠时为null。
     */
    public Double deductionAmount;

    /**
     * 这项优惠与促销码的关系。
     * VALID表示由本次传入的促销码带来；REQUEST_NO_CODE表示不依赖促销码（如账号已有的折扣）。
     */
    public String discountCodeStatus;

    /**
     * 优惠的生效时长，与promotionSaleCycleUnit一起使用；不限时长时为null。
     */
    public Integer promotionSaleCycle;

    /**
     * 优惠生效时长的单位：DAY或MONTH；不限时长时为null。
     */
    public String promotionSaleCycleUnit;

    public String getDiscountName() {
        return this.discountName;
    }

    public void setDiscountName(String discountName) {
        this.discountName = discountName;
    }

    public Double getStrength() {
        return this.strength;
    }

    public void setStrength(Double strength) {
        this.strength = strength;
    }

    public Double getDeductionAmount() {
        return this.deductionAmount;
    }

    public void setDeductionAmount(Double deductionAmount) {
        this.deductionAmount = deductionAmount;
    }

    public String getDiscountCodeStatus() {
        return this.discountCodeStatus;
    }

    public void setDiscountCodeStatus(String discountCodeStatus) {
        this.discountCodeStatus = discountCodeStatus;
    }

    public Integer getPromotionSaleCycle() {
        return this.promotionSaleCycle;
    }

    public void setPromotionSaleCycle(Integer promotionSaleCycle) {
        this.promotionSaleCycle = promotionSaleCycle;
    }

    public String getPromotionSaleCycleUnit() {
        return this.promotionSaleCycleUnit;
    }

    public void setPromotionSaleCycleUnit(String promotionSaleCycleUnit) {
        this.promotionSaleCycleUnit = promotionSaleCycleUnit;
    }

}