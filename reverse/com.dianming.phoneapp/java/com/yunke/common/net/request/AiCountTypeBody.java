package com.yunke.common.net.request;
public class AiCountTypeBody implements com.yunke.common.net.request.Body {
    private int analysisType;
    private String platform;

    public AiCountTypeBody()
    {
        return;
    }

    public com.yunke.common.net.request.AiCountTypeBody setAnalysisPlatform(String p1)
    {
        this.platform = p1;
        return this;
    }

    public com.yunke.common.net.request.AiCountTypeBody setAnalysisType(int p1)
    {
        this.analysisType = p1;
        return this;
    }
}
