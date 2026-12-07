package com.yunke.whats4b.bean;
public class TroopMemberInfo {
    String age;
    String datetime;
    String friendNick;
    String joinTime;
    String lastActiveTime;
    String memberUin;
    String pyFriendNick;
    String remark;
    String sex;
    String status;
    String troopUin;
    String vipLevel;

    public TroopMemberInfo()
    {
        return;
    }

    public TroopMemberInfo(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12)
    {
        this.troopUin = p1;
        this.memberUin = p2;
        this.friendNick = p3;
        this.datetime = p4;
        this.joinTime = p5;
        this.lastActiveTime = p6;
        this.remark = p7;
        this.age = p8;
        this.sex = p9;
        this.status = p10;
        this.vipLevel = p11;
        this.pyFriendNick = p12;
        return;
    }

    public String getAge()
    {
        return this.age;
    }

    public String getDatetime()
    {
        return this.datetime;
    }

    public String getFriendNick()
    {
        return this.friendNick;
    }

    public String getJoinTime()
    {
        return this.joinTime;
    }

    public String getLastActiveTime()
    {
        return this.lastActiveTime;
    }

    public String getMemberUin()
    {
        return this.memberUin;
    }

    public String getPyFriendNick()
    {
        return this.pyFriendNick;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public String getSex()
    {
        return this.sex;
    }

    public String getStatus()
    {
        return this.status;
    }

    public String getTroopUin()
    {
        return this.troopUin;
    }

    public String getVipLevel()
    {
        return this.vipLevel;
    }

    public void setAge(String p1)
    {
        this.age = p1;
        return;
    }

    public void setDatetime(String p1)
    {
        this.datetime = p1;
        return;
    }

    public void setFriendNick(String p1)
    {
        this.friendNick = p1;
        return;
    }

    public void setJoinTime(String p1)
    {
        this.joinTime = p1;
        return;
    }

    public void setLastActiveTime(String p1)
    {
        this.lastActiveTime = p1;
        return;
    }

    public void setMemberUin(String p1)
    {
        this.memberUin = p1;
        return;
    }

    public void setPyFriendNick(String p1)
    {
        this.pyFriendNick = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }

    public void setSex(String p1)
    {
        this.sex = p1;
        return;
    }

    public void setStatus(String p1)
    {
        this.status = p1;
        return;
    }

    public void setTroopUin(String p1)
    {
        this.troopUin = p1;
        return;
    }

    public void setVipLevel(String p1)
    {
        this.vipLevel = p1;
        return;
    }
}
