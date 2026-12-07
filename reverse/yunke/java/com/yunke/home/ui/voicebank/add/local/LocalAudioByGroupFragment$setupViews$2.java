package com.yunke.home.ui.voicebank.add.local;
final class LocalAudioByGroupFragment$setupViews$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment this$0;

    public LocalAudioByGroupFragment$setupViews$2(com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        int v4_2 = com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.N(this.this$0);
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
            v4_2 = 0;
        }
        android.content.Context v1_1 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        android.content.Intent v3_2 = this.this$0.getString(com.yunke.home.R$string.add_voice);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getString(...)");
        v4_2.launch(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsActivity.Companion.build(v1_1, v3_2, 0));
        return;
    }
}
