package com.yunke.module_api.bean;
public final class PreciseClueTaskBean {
    private final java.util.List advancedInfo;
    private final com.yunke.module_api.bean.PreciseClueTaskBaseInfoBean basicInfo;
    private final int count;
    private final String deviceId;
    private final String industryId;
    private final String level1ScenesId;
    private final String level2ScenesId;

    public PreciseClueTaskBean(String p1, String p2, String p3, String p4, int p5, java.util.List p6, com.yunke.module_api.bean.PreciseClueTaskBaseInfoBean p7)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p7.getClass();
        this.deviceId = p1;
        this.industryId = p2;
        this.level1ScenesId = p3;
        this.level2ScenesId = p4;
        this.count = p5;
        this.advancedInfo = p6;
        this.basicInfo = p7;
        return;
    }

    public synthetic PreciseClueTaskBean(String p9, String p10, String p11, String p12, int p13, java.util.List p14, com.yunke.module_api.bean.PreciseClueTaskBaseInfoBean p15, int p16, kotlin.jvm.internal.DefaultConstructorMarker p17)
    {
        if ((p16 & 16) != 0) {
            p13 = 50;
        }
        this(p9, p10, p11, p12, p13, p14, p15);
        return;
    }

    public final java.util.List getAdvancedInfo()
    {
        return this.advancedInfo;
    }

    public final com.yunke.module_api.bean.PreciseClueTaskBaseInfoBean getBasicInfo()
    {
        return this.basicInfo;
    }

    public final int getCount()
    {
        return this.count;
    }

    public final String getDeviceId()
    {
        return this.deviceId;
    }

    public final String getIndustryId()
    {
        return this.industryId;
    }

    public final String getLevel1ScenesId()
    {
        return this.level1ScenesId;
    }

    public final String getLevel2ScenesId()
    {
        return this.level2ScenesId;
    }
}
