package com.yunke.common.net.entity;
public class WxUserInfoEntity implements x2.b {
    private String city;
    private String country;
    private String headimgurl;
    private String nickname;
    private String openid;
    private java.util.List privilege;
    private String province;
    private String sex;
    private String unionid;

    public WxUserInfoEntity()
    {
        return;
    }

    public String getCity()
    {
        return this.city;
    }

    public String getCountry()
    {
        return this.country;
    }

    public String getHeadimgurl()
    {
        return this.headimgurl;
    }

    public String getNickname()
    {
        return this.nickname;
    }

    public String getOpenid()
    {
        return this.openid;
    }

    public java.util.List getPrivilege()
    {
        return this.privilege;
    }

    public String getProvince()
    {
        return this.province;
    }

    public String getUnionid()
    {
        return this.unionid;
    }

    public void setCity(String p1)
    {
        this.city = p1;
        return;
    }

    public void setCountry(String p1)
    {
        this.country = p1;
        return;
    }

    public void setHeadimgurl(String p1)
    {
        this.headimgurl = p1;
        return;
    }

    public void setNickname(String p1)
    {
        this.nickname = p1;
        return;
    }

    public void setOpenid(String p1)
    {
        this.openid = p1;
        return;
    }

    public void setPrivilege(java.util.List p1)
    {
        this.privilege = p1;
        return;
    }

    public void setProvince(String p1)
    {
        this.province = p1;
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
        v0_1.append("WxUserInfoEntity{openid=\'");
        v0_1.append(this.openid);
        v0_1.append(39);
        v0_1.append(", nickname=\'");
        v0_1.append(this.nickname);
        v0_1.append(39);
        v0_1.append(", sex=\'");
        v0_1.append(this.sex);
        v0_1.append(39);
        v0_1.append(", province=\'");
        v0_1.append(this.province);
        v0_1.append(39);
        v0_1.append(", city=\'");
        v0_1.append(this.city);
        v0_1.append(39);
        v0_1.append(", country=\'");
        v0_1.append(this.country);
        v0_1.append(39);
        v0_1.append(", headimgurl=\'");
        v0_1.append(this.headimgurl);
        v0_1.append(39);
        v0_1.append(", unionid=\'");
        v0_1.append(this.unionid);
        v0_1.append(39);
        v0_1.append(", privilege=");
        v0_1.append(this.privilege);
        v0_1.append(125);
        return v0_1.toString();
    }
}
