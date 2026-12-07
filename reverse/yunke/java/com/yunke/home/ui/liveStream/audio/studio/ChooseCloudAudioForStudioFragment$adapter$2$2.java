package com.yunke.home.ui.liveStream.audio.studio;
final class ChooseCloudAudioForStudioFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment this$0;

    public ChooseCloudAudioForStudioFragment$adapter$2$2(com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p7)
    {
        String v7_5 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.Q(this.this$0).getItem(p7));
        if (v7_5 != null) {
            String v7_7 = ((com.yunke.home.model.response.AudioLibrary) v7_5.getPayload());
            if (v7_7 != null) {
                com.yunke.home.ui.videobank.play.VideoPlayFragment v0_2 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
                android.os.Bundle v1_1 = new android.os.Bundle();
                java.io.File v2_1 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v7_7.getUrl()));
                if (!w.b.a(v2_1)) {
                    v1_1.putString("uri", v7_7.getUrl());
                } else {
                    v1_1.putString("uri", v2_1.getAbsolutePath());
                }
                v0_2.setArguments(v1_1);
                v0_2.show(this.this$0.getChildFragmentManager(), "VideoPlayFragment");
            }
        }
        return;
    }
}
