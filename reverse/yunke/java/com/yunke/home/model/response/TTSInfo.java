package com.yunke.home.model.response;
public final class TTSInfo {
    private boolean isSelected;
    private int order;
    private final int packageDuration;
    private final String packageName;
    private final int status;
    private final int taskCount;
    private final String uuid;

    public TTSInfo(int p2, String p3, int p4, String p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "uuid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "packageName");
        this.status = p2;
        this.uuid = p3;
        this.taskCount = p4;
        this.packageName = p5;
        this.packageDuration = p6;
        return;
    }

    public boolean equals(Object p3)
    {
        if (this != p3) {
            String v0_0;
            if (p3 == null) {
                v0_0 = 0;
            } else {
                v0_0 = p3.getClass();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.model.response.TTSInfo, v0_0)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p3, "null cannot be cast to non-null type com.yunke.home.model.response.TTSInfo");
                return kotlin.jvm.internal.Intrinsics.areEqual(this.uuid, ((com.yunke.home.model.response.TTSInfo) p3).uuid);
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getOrder()
    {
        return this.order;
    }

    public final int getPackageDuration()
    {
        return this.packageDuration;
    }

    public final String getPackageName()
    {
        return this.packageName;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final int getTaskCount()
    {
        return this.taskCount;
    }

    public final String getUuid()
    {
        return this.uuid;
    }

    public int hashCode()
    {
        return this.uuid.hashCode();
    }

    public final boolean isSelected()
    {
        return this.isSelected;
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
