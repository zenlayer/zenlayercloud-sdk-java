package com.zenlayercloud.zks20261201.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class UninstallClusterAddonsRequest extends TeaModel {


    /**
     * 集群ID。
     */
    public String clusterId;

    /**
     * 要卸载的组件名称。
     * 可通过调用 **DescribeClusterAddons** 获取。
     * 同一组件不能重复指定。
     */
    public List<String> addonNames;

    /**
     * 保证请求幂等性的客户端令牌，由您生成，最长64个字符，只能包含ASCII可打印字符，区分大小写，同一账号下同一接口内唯一。
     * 不传时不做幂等校验。
     * 使用相同的令牌与相同的参数重试时，返回首次成功请求的结果，不会重复执行；令牌相同而参数不同时返回 `INVALID_PARAMETER_CLIENT_TOKEN_REUSED`；首次请求仍在处理中时返回 `OPERATION_DENIED_REQUEST_IN_PROGRESS`，请稍后用同一令牌重试。
     * 只记录成功的请求：请求返回错误后可以用同一令牌重新提交。
     * 令牌至少保留24小时。
     * 受理后异步任务失败时，相同令牌仍返回原结果，需要重新执行时请使用新的令牌。
     */
    public String clientToken;

    public String getClusterId() {
        return this.clusterId;
    }

    public void setClusterId(String clusterId) {
        this.clusterId = clusterId;
    }

    public List<String> getAddonNames() {
        return this.addonNames;
    }

    public void setAddonNames(List<String> addonNames) {
        this.addonNames = addonNames;
    }

    public String getClientToken() {
        return this.clientToken;
    }

    public void setClientToken(String clientToken) {
        this.clientToken = clientToken;
    }

}