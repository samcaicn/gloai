package com.yunke.common.net.entity.redenvelopes;
public class RedEnvelopesPayDataEntity implements x2.b {
    private String id;
    private com.yunke.common.net.entity.redenvelopes.RedEnvelopesPayEntity wechatResult;

    public RedEnvelopesPayDataEntity()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public com.yunke.common.net.entity.redenvelopes.RedEnvelopesPayEntity getWechatResult()
    {
        return this.wechatResult;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setWechatResult(com.yunke.common.net.entity.redenvelopes.RedEnvelopesPayEntity p1)
    {
        this.wechatResult = p1;
        return;
    }
}
