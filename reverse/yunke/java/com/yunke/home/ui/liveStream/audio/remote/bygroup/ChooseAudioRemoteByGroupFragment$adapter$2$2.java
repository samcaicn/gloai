package com.yunke.home.ui.liveStream.audio.remote.bygroup;
final class ChooseAudioRemoteByGroupFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment this$0;

    public ChooseAudioRemoteByGroupFragment$adapter$2$2(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment p1)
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
        String v7_6 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment.J(this.this$0).getItem(p7));
        if (v7_6 != null) {
            com.yunke.home.ui.videobank.play.VideoPlayFragment v0_3 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
            android.os.Bundle v1_0 = new android.os.Bundle();
            java.io.File v2_1 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v7_6.getVideo().getUrl()));
            if (!w.b.a(v2_1)) {
                v1_0.putString("uri", v7_6.getVideo().getUrl());
            } else {
                v1_0.putString("uri", v2_1.getAbsolutePath());
            }
            v0_3.setArguments(v1_0);
            v0_3.show(this.this$0.getChildFragmentManager(), "VideoPlayFragment");
            return;
        } else {
            return;
        }
    }
}
