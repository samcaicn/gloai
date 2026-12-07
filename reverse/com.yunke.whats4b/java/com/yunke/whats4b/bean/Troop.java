package com.yunke.whats4b.bean;
public class Troop {
    String nemberMax;
    String nemberNum;
    String time;
    String troopMemo;
    String troopName;
    String troopOwnerUin;
    String troopUin;
    String uinJoinTime;

    public Troop()
    {
        return;
    }

    public Troop(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        this.troopName = p1;
        this.troopUin = p2;
        this.troopOwnerUin = p3;
        this.nemberNum = p4;
        this.nemberMax = p5;
        this.troopMemo = p6;
        this.uinJoinTime = p7;
        this.time = p8;
        return;
    }

    public String getNemberMax()
    {
        return this.nemberMax;
    }

    public String getNemberNum()
    {
        return this.nemberNum;
    }

    public String getTime()
    {
        return this.time;
    }

    public String getTroopMemo()
    {
        return this.troopMemo;
    }

    public String getTroopName()
    {
        return this.troopName;
    }

    public String getTroopOwnerUin()
    {
        return this.troopOwnerUin;
    }

    public String getTroopUin()
    {
        return this.troopUin;
    }

    public String getUinJoinTime()
    {
        return this.uinJoinTime;
    }

    public void setNemberMax(String p1)
    {
        this.nemberMax = p1;
        return;
    }

    public void setNemberNum(String p1)
    {
        this.nemberNum = p1;
        return;
    }

    public void setTime(String p1)
    {
        this.time = p1;
        return;
    }

    public void setTroopMemo(String p1)
    {
        this.troopMemo = p1;
        return;
    }

    public void setTroopName(String p1)
    {
        this.troopName = p1;
        return;
    }

    public void setTroopOwnerUin(String p1)
    {
        this.troopOwnerUin = p1;
        return;
    }

    public void setTroopUin(String p1)
    {
        this.troopUin = p1;
        return;
    }

    public void setUinJoinTime(String p1)
    {
        this.uinJoinTime = p1;
        return;
    }
}
