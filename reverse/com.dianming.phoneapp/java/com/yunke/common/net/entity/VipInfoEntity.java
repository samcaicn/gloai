package com.yunke.common.net.entity;
public class VipInfoEntity implements x2.b {
    private String deadLine;
    private com.yunke.common.net.entity.MemberType memberType;
    private boolean probation;
    private String vipToken;
    private String vipType;
    private String wxzType;

    public VipInfoEntity()
    {
        return;
    }

    public String getDeadLine()
    {
        return this.deadLine;
    }

    public String getIsVip()
    {
        try {
            if (!com.yunke.common.utils.r.a(com.yunke.common.i.c().r()).toUpperCase().equals(this.vipToken)) {
                return "0";
            } else {
                return "1";
            }
        } catch (Exception v1_1) {
            v1_1.getMessage();
            return "0";
        }
    }

    public com.yunke.common.net.entity.MemberType getMemberType()
    {
        return this.memberType;
    }

    public String getVipToken()
    {
        return this.vipToken;
    }

    public String getVipType()
    {
        return this.vipType;
    }

    public String getWxzType()
    {
        return this.wxzType;
    }

    public boolean isProbation()
    {
        return this.probation;
    }

    public void setDeadLine(String p1)
    {
        this.deadLine = p1;
        return;
    }

    public void setMemberType(com.yunke.common.net.entity.MemberType p1)
    {
        this.memberType = p1;
        return;
    }

    public void setProbation(boolean p1)
    {
        this.probation = p1;
        return;
    }

    public void setVipToken(String p1)
    {
        this.vipToken = p1;
        return;
    }

    public void setVipType(String p1)
    {
        this.vipType = p1;
        return;
    }

    public void setWxzType(String p1)
    {
        this.wxzType = p1;
        return;
    }
}
