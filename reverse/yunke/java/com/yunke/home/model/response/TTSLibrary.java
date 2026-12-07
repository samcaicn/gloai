package com.yunke.home.model.response;
public final class TTSLibrary {
    private long duration;
    private boolean isSelected;
    private com.yunke.home.model.vo.MaterialPlatformItem materialItem;
    private int order;
    private final String speakName;
    private final int status;
    private final String targetUrl;
    private final String uuid;

    public TTSLibrary(String p2, String p3, long p4, int p6, String p7, com.yunke.home.model.vo.MaterialPlatformItem p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "uuid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "speakName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "materialItem");
        this.uuid = p2;
        this.targetUrl = p3;
        this.duration = p4;
        this.status = p6;
        this.speakName = p7;
        this.materialItem = p8;
        return;
    }

    public synthetic TTSLibrary(String p15, String p16, long p17, int p19, String p20, com.yunke.home.model.vo.MaterialPlatformItem p21, int p22, kotlin.jvm.internal.DefaultConstructorMarker p23)
    {
        long v5;
        if ((p22 & 4) == 0) {
            v5 = p17;
        } else {
            v5 = 0;
        }
        com.yunke.home.model.response.TTSLibrary v2;
        String v3;
        String v4;
        com.yunke.home.model.vo.MaterialPlatformItem v9_1;
        int v7_0;
        String v8_0;
        if ((p22 & 32) == 0) {
            v9_1 = p21;
            v2 = this;
            v3 = p15;
            v4 = p16;
            v7_0 = p19;
            v8_0 = p20;
        } else {
            v9_1 = new com.yunke.home.model.vo.MaterialPlatformItem(com.yunke.home.view.MaterialState.INIT, 0, com.yunke.home.R$drawable.icon_download, android.graphics.Color.parseColor("#0270F5"), 2, 0);
            v2 = this;
            v3 = p15;
            v4 = p16;
            v8_0 = p20;
            v7_0 = p19;
        }
        v2(v3, v4, v5, v7_0, v8_0, v9_1);
        return;
    }

    public final void addOrUpdateProgress(com.yunke.home.view.MaterialState p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        this.materialItem.setState(p2);
        this.materialItem.setDownloadProgress(p3);
        return;
    }

    public final void addOrUpdateState(com.yunke.home.view.MaterialState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        this.materialItem.setState(p2);
        return;
    }

    public final int getDownloadProgress()
    {
        if (this.materialItem.getState() != com.yunke.home.view.MaterialState.DOWNLOAD) {
            return this.materialItem.getDownloadProgress();
        } else {
            return 100;
        }
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final com.yunke.home.model.vo.MaterialPlatformItem getMaterialItem()
    {
        return this.materialItem;
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final String getSpeakName()
    {
        return this.speakName;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final String getTargetUrl()
    {
        return this.targetUrl;
    }

    public final String getUuid()
    {
        return this.uuid;
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final void setDuration(long p1)
    {
        this.duration = p1;
        return;
    }

    public final void setMaterialItem(com.yunke.home.model.vo.MaterialPlatformItem p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.materialItem = p2;
        return;
    }

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }
}
