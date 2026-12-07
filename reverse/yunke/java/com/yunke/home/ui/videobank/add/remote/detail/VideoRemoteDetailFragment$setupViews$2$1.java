package com.yunke.home.ui.videobank.add.remote.detail;
final class VideoRemoteDetailFragment$setupViews$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic java.util.ArrayList $videoLibraries;
    final synthetic com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailFragment this$0;

    public VideoRemoteDetailFragment$setupViews$2$1(java.util.ArrayList p1, com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailFragment p2)
    {
        this.$videoLibraries = p1;
        this.this$0 = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p4)
    {
        String v4_4 = ((com.yunke.home.model.response.VideoLibrary) this.$videoLibraries.get(p4));
        com.yunke.home.ui.videobank.play.VideoPlayFragment v0_2 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("uri", v4_4.getUrl());
        v0_2.setArguments(v1_1);
        v0_2.show(this.this$0.getChildFragmentManager(), "VideoPlayFragment");
        return;
    }
}
