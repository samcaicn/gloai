package com.yunke.home.ui.videobank.add.cloud;
public final class CloudVideoByGroupFragment$Companion {

    private CloudVideoByGroupFragment$Companion()
    {
        return;
    }

    public synthetic CloudVideoByGroupFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment newInstance$default(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment$Companion p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.newInstance(p1);
    }

    public final com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment newInstance(boolean p3)
    {
        this = new com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("embedded", p3);
        this.setArguments(v0_1);
        return this;
    }
}
