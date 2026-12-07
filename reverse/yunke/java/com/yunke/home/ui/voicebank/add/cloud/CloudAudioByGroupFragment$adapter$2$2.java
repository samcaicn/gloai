package com.yunke.home.ui.voicebank.add.cloud;
final class CloudAudioByGroupFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment this$0;

    public CloudAudioByGroupFragment$adapter$2$2(com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment p1)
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
        String v7_6 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.Q(this.this$0).getItem(p7));
        if (v7_6 != null) {
            String v7_8 = ((com.yunke.home.model.response.AudioLibrary) v7_6.getPayload());
            if (v7_8 != null) {
                com.yunke.home.ui.videobank.play.VideoPlayFragment v0_1 = v7_8.getUrl();
                if ((v0_1 != null) && (v0_1.length() != 0)) {
                    com.yunke.home.ui.videobank.play.VideoPlayFragment v0_4 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
                    android.os.Bundle v1_1 = new android.os.Bundle();
                    java.io.File v2_1 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v7_8.getUrl()));
                    if (!w.b.a(v2_1)) {
                        v1_1.putString("uri", v7_8.getUrl());
                    } else {
                        v1_1.putString("uri", v2_1.getAbsolutePath());
                    }
                    v0_4.setArguments(v1_1);
                    v0_4.show(this.this$0.getChildFragmentManager(), "VideoPlayFragment");
                    return;
                } else {
                    androidx.fragment.app.FragmentManager v6_4 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v6_4, "音频链接无效");
                }
            }
        }
        return;
    }
}
