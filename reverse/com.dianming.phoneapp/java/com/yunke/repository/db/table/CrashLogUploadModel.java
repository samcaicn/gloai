package com.yunke.repository.db.table;
public final class CrashLogUploadModel {
    private final Integer appVersionCode;
    private final String appVersionName;
    private final int crashCount;
    private final long createdAt;
    private final String dayKey;
    private final String deviceModel;
    private final int errorCount;
    private final Long lastUploadTime;
    private final int scriptErrorCount;
    private final long updatedAt;
    private final int uploadStatus;
    private final int uploadTrigger;
    private final int uploadTryCount;

    public CrashLogUploadModel(String p2, long p3, long p5, int p7, int p8, int p9, int p10, int p11, int p12, Long p13, Integer p14, String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dayKey");
        this.dayKey = p2;
        this.createdAt = p3;
        this.updatedAt = p5;
        this.crashCount = p7;
        this.scriptErrorCount = p8;
        this.errorCount = p9;
        this.uploadStatus = p10;
        this.uploadTrigger = p11;
        this.uploadTryCount = p12;
        this.lastUploadTime = p13;
        this.appVersionCode = p14;
        this.appVersionName = p15;
        this.deviceModel = p16;
        return;
    }

    public synthetic CrashLogUploadModel(String p20, long p21, long p23, int p25, int p26, int p27, int p28, int p29, int p30, Long p31, Integer p32, String p33, String p34, int p35, kotlin.jvm.internal.DefaultConstructorMarker p36)
    {
        int v9;
        if ((p35 & 8) == 0) {
            v9 = p25;
        } else {
            v9 = 0;
        }
        int v10;
        if ((p35 & 16) == 0) {
            v10 = p26;
        } else {
            v10 = 0;
        }
        int v11;
        if ((p35 & 32) == 0) {
            v11 = p27;
        } else {
            v11 = 0;
        }
        int v12;
        if ((p35 & 64) == 0) {
            v12 = p28;
        } else {
            v12 = 0;
        }
        int v13;
        if ((p35 & 128) == 0) {
            v13 = p29;
        } else {
            v13 = 0;
        }
        int v14;
        if ((p35 & 256) == 0) {
            v14 = p30;
        } else {
            v14 = 0;
        }
        Long v15;
        if ((p35 & 512) == 0) {
            v15 = p31;
        } else {
            v15 = 0;
        }
        Integer v16;
        if ((p35 & 1024) == 0) {
            v16 = p32;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p35 & 2048) == 0) {
            v17 = p33;
        } else {
            v17 = 0;
        }
        String v18;
        if ((p35 & 4096) == 0) {
            v18 = p34;
        } else {
            v18 = 0;
        }
        this(p20, p21, p23, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18);
        return;
    }

    public final Integer getAppVersionCode()
    {
        return this.appVersionCode;
    }

    public final String getAppVersionName()
    {
        return this.appVersionName;
    }

    public final int getCrashCount()
    {
        return this.crashCount;
    }

    public final long getCreatedAt()
    {
        return this.createdAt;
    }

    public final String getDayKey()
    {
        return this.dayKey;
    }

    public final String getDeviceModel()
    {
        return this.deviceModel;
    }

    public final int getErrorCount()
    {
        return this.errorCount;
    }

    public final Long getLastUploadTime()
    {
        return this.lastUploadTime;
    }

    public final int getScriptErrorCount()
    {
        return this.scriptErrorCount;
    }

    public final long getUpdatedAt()
    {
        return this.updatedAt;
    }

    public final int getUploadStatus()
    {
        return this.uploadStatus;
    }

    public final int getUploadTrigger()
    {
        return this.uploadTrigger;
    }

    public final int getUploadTryCount()
    {
        return this.uploadTryCount;
    }
}
