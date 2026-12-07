package com.yunke.home.ui.timbre;
final class SpeakListFragment$setupRecyclerView$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.SpeakListFragment this$0;

    public SpeakListFragment$setupRecyclerView$2(com.yunke.home.ui.timbre.SpeakListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.api.home.model.SpeakInfo) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.home.model.SpeakInfo p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "speakInfo");
        if (!kotlin.text.t.u(p4.getState(), "unknown", 1)) {
            com.yunke.home.ui.timbre.TrialListeningActivity$Companion v0_1 = p4.getDemoUrl();
            if ((v0_1 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_1))) {
                android.content.Context v3_2 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                com.yunke.home.ui.timbre.TrialListeningActivity.Companion.start(v3_2, p4, 1);
                return;
            } else {
                android.content.Context v3_4 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "requireContext(...)");
                com.yunke.home.ui.timbre.RecordSoundActivity.Companion.start(v3_4, p4);
                return;
            }
        } else {
            android.content.Context v3_6 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "requireContext(...)");
            com.yunke.home.ui.timbre.RecordSoundActivity.Companion.start(v3_6, p4);
            return;
        }
    }
}
