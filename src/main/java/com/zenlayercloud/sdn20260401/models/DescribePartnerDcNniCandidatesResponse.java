package com.zenlayercloud.sdn20260401.models;

import com.aliyun.tea.TeaModel;

import java.util.List;

/**
 * 
 */
public class DescribePartnerDcNniCandidatesResponse extends TeaModel {


    /**
     * requestId
     */
    public String requestId;

    /**
     * 带标签的候选，1~5 个，第一个为推荐项。
     */
    public List<PartnerDcNniCandidate> featuredCandidates;

    /**
     * 其余候选，按总时延升序。
     */
    public List<PartnerDcNniCandidate> otherCandidates;

    public String getRequestId() {
        return this.requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<PartnerDcNniCandidate> getFeaturedCandidates() {
        return this.featuredCandidates;
    }

    public void setFeaturedCandidates(List<PartnerDcNniCandidate> featuredCandidates) {
        this.featuredCandidates = featuredCandidates;
    }

    public List<PartnerDcNniCandidate> getOtherCandidates() {
        return this.otherCandidates;
    }

    public void setOtherCandidates(List<PartnerDcNniCandidate> otherCandidates) {
        this.otherCandidates = otherCandidates;
    }

}