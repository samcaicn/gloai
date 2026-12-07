package com.yunke.common.net.request.wechat;
public class SaveWechatAddMsgBody implements com.yunke.common.net.request.Body {
    private String applyNickname;
    private String companyCode;
    private String content;
    private String userId;

    public SaveWechatAddMsgBody()
    {
        return;
    }

    public String getApplyNickname()
    {
        return this.applyNickname;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public com.yunke.common.net.request.wechat.SaveWechatAddMsgBody setApplyNickname(String p1)
    {
        this.applyNickname = p1;
        return this;
    }

    public com.yunke.common.net.request.wechat.SaveWechatAddMsgBody setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return this;
    }

    public com.yunke.common.net.request.wechat.SaveWechatAddMsgBody setContent(String p1)
    {
        this.content = p1;
        return this;
    }

    public com.yunke.common.net.request.wechat.SaveWechatAddMsgBody setUserId(String p1)
    {
        this.userId = p1;
        return this;
    }
}
