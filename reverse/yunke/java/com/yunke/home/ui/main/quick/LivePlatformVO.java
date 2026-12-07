package com.yunke.home.ui.main.quick;
public final class LivePlatformVO {
    private final String currentVersionName;
    private final String currentVersionPackageName;
    private final int imgResId;
    private final boolean isAllowChangeVersion;
    private final com.yunke.api.live.model.LivePlatform livePlatform;
    private final String title;

    public LivePlatformVO(com.yunke.api.live.model.LivePlatform p2, String p3, int p4, boolean p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        this.livePlatform = p2;
        this.title = p3;
        this.imgResId = p4;
        this.isAllowChangeVersion = p5;
        this.currentVersionName = p6;
        this.currentVersionPackageName = p7;
        return;
    }

    public synthetic LivePlatformVO(com.yunke.api.live.model.LivePlatform p8, String p9, int p10, boolean p11, String p12, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 8) != 0) {
            p11 = 0;
        }
        String v5;
        if ((p14 & 16) == 0) {
            v5 = p12;
        } else {
            v5 = 0;
        }
        String v6;
        if ((p14 & 32) == 0) {
            v6 = p13;
        } else {
            v6 = 0;
        }
        this(p8, p9, p10, p11, v5, v6);
        return;
    }

    public final String getCurrentVersionName()
    {
        return this.currentVersionName;
    }

    public final String getCurrentVersionPackageName()
    {
        return this.currentVersionPackageName;
    }

    public final int getImgResId()
    {
        return this.imgResId;
    }

    public final com.yunke.api.live.model.LivePlatform getLivePlatform()
    {
        return this.livePlatform;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final boolean isAllowChangeVersion()
    {
        return this.isAllowChangeVersion;
    }
}
