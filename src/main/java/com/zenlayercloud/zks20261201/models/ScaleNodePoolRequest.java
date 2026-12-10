package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;


/**
 * 
 */
public class ScaleNodePoolRequest extends TeaModel {


    /**
     * 节点池ID。
     */
    public String nodePoolId;

    /**
     * 新增节点数（增量）。
     * 扩容后节点池的节点数不能超过单池上限（50），单次新增同样不超过 50。
     */
    public Integer count;

    /**
     * 市场营销的相关选项（促销码、POC代金券）。
     * 本次扩容新建的节点实例的订单使用，不沿用创建节点池时传的码。
     * 促销码无效时不报错，只是不享受优惠；usePocVoucher 为 true 而账号没有可用的 POC 代金券时，对应节点创建失败。
     */
    public MarketingInfo marketingOptions;

    /**
     * 保证请求幂等性的客户端令牌，由您生成，最长64个字符，只能包含ASCII可打印字符，区分大小写，同一账号下同一接口内唯一。
     * 不传时不做幂等校验。
     * 使用相同的令牌与相同的参数重试时，返回首次成功请求的结果，不会重复执行；令牌相同而参数不同时返回 `INVALID_PARAMETER_CLIENT_TOKEN_REUSED`；首次请求仍在处理中时返回 `OPERATION_DENIED_REQUEST_IN_PROGRESS`，请稍后用同一令牌重试。
     * 只记录成功的请求：请求返回错误后可以用同一令牌重新提交。
     * 令牌至少保留24小时。
     * 受理后异步任务失败时，相同令牌仍返回原结果，需要重新执行时请使用新的令牌。
     */
    public String clientToken;

    public String getNodePoolId() {
        return this.nodePoolId;
    }

    public void setNodePoolId(String nodePoolId) {
        this.nodePoolId = nodePoolId;
    }

    public Integer getCount() {
        return this.count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public MarketingInfo getMarketingOptions() {
        return this.marketingOptions;
    }

    public void setMarketingOptions(MarketingInfo marketingOptions) {
        this.marketingOptions = marketingOptions;
    }

    public String getClientToken() {
        return this.clientToken;
    }

    public void setClientToken(String clientToken) {
        this.clientToken = clientToken;
    }

}