package com.yunke.home.ui.liveStream.video.studio;
public final class ChooseCloudVideoForStudioFragment$Companion {

    private ChooseCloudVideoForStudioFragment$Companion()
    {
        return;
    }

    public synthetic ChooseCloudVideoForStudioFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment chooseBackgroundVideo()
    {
        this = new com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("background_video", 1);
        this.setArguments(v0_1);
        return this;
    }

    public final com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment chooseFrontGroundVideo()
    {
        this = new com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBoolean("background_video", 0);
        this.setArguments(v0_1);
        return this;
    }
}
