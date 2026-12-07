package com.yunke.home.ui.ttsbank.choose;
public final class TTSChooseFragment$c implements c1.b {
    public final synthetic com.yunke.home.ui.ttsbank.choose.TTSChooseFragment a;

    public TTSChooseFragment$c(com.yunke.home.ui.ttsbank.choose.TTSChooseFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p2)
    {
        if (!com.yunke.home.ui.ttsbank.choose.TTSChooseFragment.N(this.a).c().isEmpty()) {
            com.yunke.home.ui.ttsbank.choose.TTSChooseFragment.P(this.a);
            return;
        } else {
            com.yunke.home.ui.ttsbank.choose.TTSChooseFragment v1_2 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v1_2, "请选择TTS语音包");
            return;
        }
    }
}
