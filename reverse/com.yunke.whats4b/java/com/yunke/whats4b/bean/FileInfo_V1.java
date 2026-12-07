package com.yunke.whats4b.bean;
public class FileInfo_V1 {
    String appId;
    String clientAppDataId;
    String createTime;
    String fakeAeskey;
    String fakeSignature;
    String fileFullPath;
    String fullXml;
    String isUpload;
    String isUseCdn;
    String lastModifyTime;
    String mediaId;
    String mediaSvrId;
    String msgInfoId;
    String netTimes;
    String offset;
    String owner;
    String sdkVer;
    String signature;
    String status;
    String totalLen;
    String type;

    public FileInfo_V1()
    {
        return;
    }

    public FileInfo_V1(String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, String p22, String p23)
    {
        this.owner = p3;
        this.appId = p4;
        this.sdkVer = p5;
        this.mediaSvrId = p6;
        this.mediaId = p7;
        this.clientAppDataId = p8;
        this.type = p9;
        this.totalLen = p10;
        this.offset = p11;
        this.isUpload = p12;
        this.createTime = p13;
        this.lastModifyTime = p14;
        this.fileFullPath = p15;
        this.fullXml = p16;
        this.msgInfoId = p17;
        this.netTimes = p18;
        this.isUseCdn = p19;
        this.signature = p20;
        this.fakeAeskey = p21;
        this.fakeSignature = p22;
        this.status = p23;
        return;
    }

    public String getAppId()
    {
        return this.appId;
    }

    public String getClientAppDataId()
    {
        return this.clientAppDataId;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getFakeAeskey()
    {
        return this.fakeAeskey;
    }

    public String getFakeSignature()
    {
        return this.fakeSignature;
    }

    public String getFileFullPath()
    {
        return this.fileFullPath;
    }

    public String getFullXml()
    {
        return this.fullXml;
    }

    public String getIsUpload()
    {
        return this.isUpload;
    }

    public String getIsUseCdn()
    {
        return this.isUseCdn;
    }

    public String getLastModifyTime()
    {
        return this.lastModifyTime;
    }

    public String getMediaId()
    {
        return this.mediaId;
    }

    public String getMediaSvrId()
    {
        return this.mediaSvrId;
    }

    public String getMsgInfoId()
    {
        return this.msgInfoId;
    }

    public String getNetTimes()
    {
        return this.netTimes;
    }

    public String getOffset()
    {
        return this.offset;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public String getSdkVer()
    {
        return this.sdkVer;
    }

    public String getSignature()
    {
        return this.signature;
    }

    public String getStatus()
    {
        return this.status;
    }

    public String getTotalLen()
    {
        return this.totalLen;
    }

    public String getType()
    {
        return this.type;
    }

    public void setAppId(String p1)
    {
        this.appId = p1;
        return;
    }

    public void setClientAppDataId(String p1)
    {
        this.clientAppDataId = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setFakeAeskey(String p1)
    {
        this.fakeAeskey = p1;
        return;
    }

    public void setFakeSignature(String p1)
    {
        this.fakeSignature = p1;
        return;
    }

    public void setFileFullPath(String p1)
    {
        this.fileFullPath = p1;
        return;
    }

    public void setFullXml(String p1)
    {
        this.fullXml = p1;
        return;
    }

    public void setIsUpload(String p1)
    {
        this.isUpload = p1;
        return;
    }

    public void setIsUseCdn(String p1)
    {
        this.isUseCdn = p1;
        return;
    }

    public void setLastModifyTime(String p1)
    {
        this.lastModifyTime = p1;
        return;
    }

    public void setMediaId(String p1)
    {
        this.mediaId = p1;
        return;
    }

    public void setMediaSvrId(String p1)
    {
        this.mediaSvrId = p1;
        return;
    }

    public void setMsgInfoId(String p1)
    {
        this.msgInfoId = p1;
        return;
    }

    public void setNetTimes(String p1)
    {
        this.netTimes = p1;
        return;
    }

    public void setOffset(String p1)
    {
        this.offset = p1;
        return;
    }

    public void setOwner(String p1)
    {
        this.owner = p1;
        return;
    }

    public void setSdkVer(String p1)
    {
        this.sdkVer = p1;
        return;
    }

    public void setSignature(String p1)
    {
        this.signature = p1;
        return;
    }

    public void setStatus(String p1)
    {
        this.status = p1;
        return;
    }

    public void setTotalLen(String p1)
    {
        this.totalLen = p1;
        return;
    }

    public void setType(String p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        return new StringBuilder().append("FileInfo_V1{owner=\'").append(this.owner).append(39).append(", appId=\'").append(this.appId).append(39).append(", sdkVer=\'").append(this.sdkVer).append(int v1_3).append(", mediaSvrId=\'").append(this.mediaSvrId).append(39).append(", mediaId=\'").append(this.mediaId).append(39).append(", clientAppDataId=\'").append(this.clientAppDataId).append(39).append(", type=\'").append(this.type).append(v1_3).append(", totalLen=\'").append(this.totalLen).append(39).append(", offset=\'").append(this.offset).append(39).append(", isUpload=\'").append(this.isUpload).append(39).append(", createTime=\'").append(this.createTime).append(v1_3).append(", lastModifyTime=\'").append(this.lastModifyTime).append(39).append(", fileFullPath=\'").append(this.fileFullPath).append(39).append(", fullXml=\'").append(this.fullXml).append(39).append(", msgInfoId=\'").append(this.msgInfoId).append(v1_3).append(", netTimes=\'").append(this.netTimes).append(39).append(", isUseCdn=\'").append(this.isUseCdn).append(39).append(", signature=\'").append(this.signature).append(39).append(", fakeAeskey=\'").append(this.fakeAeskey).append(v1_3).append(", fakeSignature=\'").append(this.fakeSignature).append(39).append(", status=\'").append(this.status).append(39).append(125).toString();
    }
}
