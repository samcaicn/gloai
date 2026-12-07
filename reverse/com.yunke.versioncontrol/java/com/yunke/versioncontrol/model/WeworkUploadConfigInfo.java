package com.yunke.versioncontrol.model;
public class WeworkUploadConfigInfo {
    public String PushType;
    public String companyCode;
    public long end;
    public int isForce;
    public int pushWay;
    public int reType;
    public long start;
    public int type;
    public long uploadedTime;
    public String userId;
    public String websocket;
    public String wxId;

    public WeworkUploadConfigInfo()
    {
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder("WeworkUploadConfigInfo{companyCode=\'");
        v0_1.append(this.companyCode);
        v0_1.append("\', PushType=\'");
        v0_1.append(this.PushType);
        v0_1.append("\', reType=");
        v0_1.append(this.reType);
        v0_1.append(", pushWay=");
        v0_1.append(this.pushWay);
        v0_1.append(", websocket=\'");
        v0_1.append(this.websocket);
        v0_1.append("\', start=");
        v0_1.append(this.start);
        v0_1.append(", end=");
        v0_1.append(this.end);
        v0_1.append(", isForce=");
        v0_1.append(this.isForce);
        v0_1.append(", wxId=\'");
        v0_1.append(this.wxId);
        v0_1.append("\', type=");
        v0_1.append(this.type);
        v0_1.append(", userId=\'");
        v0_1.append(this.userId);
        v0_1.append("\', uploadedTime=");
        v0_1.append(this.uploadedTime);
        v0_1.append(125);
        return v0_1.toString();
    }
}
