package com.yunke.versioncontrol.model;
public class WeworkStatusModel {
    public int interval;
    public long messageFetchCreateTime;
    public long messageFetchLID;
    public long messageFetchRID;
    public long messageFetchSendTime;
    public long pickCount;
    public String uin;

    public WeworkStatusModel()
    {
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder("WeworkStatusModel{uin=\'");
        v0_1.append(this.uin);
        v0_1.append("\', interval=");
        v0_1.append(this.interval);
        v0_1.append(", pickCount=");
        v0_1.append(this.pickCount);
        v0_1.append(", messageFetchLID=");
        v0_1.append(this.messageFetchLID);
        v0_1.append(", messageFetchRID=");
        v0_1.append(this.messageFetchRID);
        v0_1.append(", messageFetchSendTime=");
        v0_1.append(this.messageFetchSendTime);
        v0_1.append(", messageFetchCreateTime=");
        v0_1.append(this.messageFetchCreateTime);
        v0_1.append(125);
        return v0_1.toString();
    }
}
