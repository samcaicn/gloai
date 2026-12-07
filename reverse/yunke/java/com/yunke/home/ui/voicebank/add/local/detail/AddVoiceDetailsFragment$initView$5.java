package com.yunke.home.ui.voicebank.add.local.detail;
public final class AddVoiceDetailsFragment$initView$5 implements com.yunke.home.view.RecordButton$a {
    public final synthetic com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment a;

    public AddVoiceDetailsFragment$initView$5(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.io.File p7, long p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "recordFile");
        long v1_6 = p7.exists();
        int v2_2 = p7.length();
        int v4_2 = new StringBuilder();
        v4_2.append("recordPath=");
        v4_2.append(v1_6);
        v4_2.append(" length=");
        v4_2.append(v2_2);
        v4_2.append(" duration=");
        v4_2.append(p8);
        int v2_1 = new Object[0];
        timber.log.Timber.a.a(v4_2.toString(), v2_1);
        if (p8 >= 1000) {
            if (p7.exists()) {
                Throwable v6_1 = this.a;
                Throwable v0_6 = new com.luck.picture.lib.entity.LocalMedia();
                v0_6.setFileName(p7.getName());
                v0_6.setRealPath(p7.getPath());
                v0_6.setSize(p7.length());
                v0_6.setDuration(p8);
                com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.H(v6_1, v0_6);
                return;
            } else {
                return;
            }
        } else {
            android.content.Context v9_1 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v9_1, "录音时间过短");
            try {
                kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment$initView$5$onRecordFinishListener$1$1(p7, 0), 3, 0);
                return;
            } catch (Throwable v0_10) {
                timber.log.Timber.a.s(v0_10);
                return;
            }
        }
    }
}
