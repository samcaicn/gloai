package com.yunke.common.net.entity;
public class WxAuthEntity implements x2.b {
    private String access_token;
    private String expires_in;
    private String openid;
    private String refresh_token;
    private String scope;
    private String unionid;

    public WxAuthEntity()
    {
        return;
    }

    public String getAccess_token()
    {
        return this.access_token;
    }

    public String getOpenid()
    {
        return this.openid;
    }

    public String getRefresh_token()
    {
        return this.refresh_token;
    }

    public String getScope()
    {
        return this.scope;
    }

    public String getUnionid()
    {
        return this.unionid;
    }

    public void setAccess_token(String p1)
    {
        this.access_token = p1;
        return;
    }

    public void setOpenid(String p1)
    {
        this.openid = p1;
        return;
    }

    public void setRefresh_token(String p1)
    {
        this.refresh_token = p1;
        return;
    }

    public void setScope(String p1)
    {
        this.scope = p1;
        return;
    }

    public void setUnionid(String p1)
    {
        this.unionid = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("WxAuthEntity{access_token=\'");
        v0_1.append(this.access_token);
        v0_1.append(39);
        v0_1.append(", expires_in=\'");
        v0_1.append(this.expires_in);
        v0_1.append(39);
        v0_1.append(", refresh_token=\'");
        v0_1.append(this.refresh_token);
        v0_1.append(39);
        v0_1.append(", openid=\'");
        v0_1.append(this.openid);
        v0_1.append(39);
        v0_1.append(", scope=\'");
        v0_1.append(this.scope);
        v0_1.append(39);
        v0_1.append(", unionid=\'");
        v0_1.append(this.unionid);
        v0_1.append(39);
        v0_1.append(125);
        return v0_1.toString();
    }
}
