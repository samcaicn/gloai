package com.yunke.home.ui.liveStream.video.cloud;
public final class CloudVideoChooseFragment$Companion {

    private CloudVideoChooseFragment$Companion()
    {
        return;
    }

    public synthetic CloudVideoChooseFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment chooseBackgroundVideo()
    {
        this = new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("background_video", 1);
        this.setArguments(v0_1);
        return this;
    }

    public final com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment chooseFrontGroundVideo()
    {
        this = new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("background_video", 0);
        this.setArguments(v0_1);
        return this;
    }
}
