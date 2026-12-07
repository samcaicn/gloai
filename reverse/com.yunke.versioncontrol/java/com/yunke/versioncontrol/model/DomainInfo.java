package com.yunke.versioncontrol.model;
public class DomainInfo {
    private String domain;
    private int isPrivate;
    private String phoneDomain;
    private String userDomain;
    private String wxzDomain;
    private String wxzNewDomain;

    public DomainInfo()
    {
        return;
    }

    public String getDomain()
    {
        return this.domain;
    }

    public int getIsPrivate()
    {
        return this.isPrivate;
    }

    public String getPhoneDomain()
    {
        return this.phoneDomain;
    }

    public String getUserDomain()
    {
        return this.userDomain;
    }

    public String getWxzDomain()
    {
        return this.wxzDomain;
    }

    public String getWxzNewDomain()
    {
        return this.wxzNewDomain;
    }

    public void setDomain(String p1)
    {
        this.domain = p1;
        return;
    }

    public void setIsPrivate(int p1)
    {
        this.isPrivate = p1;
        return;
    }

    public void setPhoneDomain(String p1)
    {
        this.phoneDomain = p1;
        return;
    }

    public void setUserDomain(String p1)
    {
        this.userDomain = p1;
        return;
    }

    public void setWxzDomain(String p1)
    {
        this.wxzDomain = p1;
        return;
    }

    public void setWxzNewDomain(String p1)
    {
        this.wxzNewDomain = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder("DomainInfo{domain=\'");
        v0_1.append(this.domain);
        v0_1.append("\', isPrivate=");
        v0_1.append(this.isPrivate);
        v0_1.append(", wxzDomain=");
        v0_1.append(this.wxzDomain);
        v0_1.append(", phoneDomain=");
        v0_1.append(this.phoneDomain);
        v0_1.append(", userDomain=");
        v0_1.append(this.userDomain);
        v0_1.append(", wxzNewDomain=");
        v0_1.append(this.wxzNewDomain);
        v0_1.append(125);
        return v0_1.toString();
    }
}
