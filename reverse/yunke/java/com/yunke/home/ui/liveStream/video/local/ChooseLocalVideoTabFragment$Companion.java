package com.yunke.home.ui.liveStream.video.local;
public final class ChooseLocalVideoTabFragment$Companion {

    private ChooseLocalVideoTabFragment$Companion()
    {
        return;
    }

    public synthetic ChooseLocalVideoTabFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment chooseBackgroundVideo()
    {
        this = new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("background_video", 1);
        this.setArguments(v0_1);
        return this;
    }

    public final com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment chooseFrontGroundVideo()
    {
        this = new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("background_video", 0);
        this.setArguments(v0_1);
        return this;
    }
}
