package com.yunke.home.ui.liveStream.video.remote;
public final class ChooseRemoteVideoTabFragment$Companion {

    private ChooseRemoteVideoTabFragment$Companion()
    {
        return;
    }

    public synthetic ChooseRemoteVideoTabFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment chooseBackgroundVideo()
    {
        this = new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("background_video", 1);
        this.setArguments(v0_1);
        return this;
    }

    public final com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment chooseFrontGroundVideo()
    {
        this = new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("background_video", 0);
        this.setArguments(v0_1);
        return this;
    }
}
