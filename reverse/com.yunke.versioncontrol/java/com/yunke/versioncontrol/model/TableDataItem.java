package com.yunke.versioncontrol.model;
public class TableDataItem {
    public String companyCode;
    public String end;
    public String failCount;
    public String hisNowTime;
    public String msgTotal;
    public String progress;
    public String start;
    public String userId;

    public TableDataItem()
    {
        return;
    }

    public TableDataItem(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        this.userId = p1;
        this.companyCode = p2;
        this.start = p3;
        this.end = p4;
        this.hisNowTime = p5;
        this.progress = p6;
        this.failCount = p7;
        this.msgTotal = p8;
        return;
    }
}
