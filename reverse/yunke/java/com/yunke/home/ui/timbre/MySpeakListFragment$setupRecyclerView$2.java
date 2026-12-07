package com.yunke.home.ui.timbre;
final class MySpeakListFragment$setupRecyclerView$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.timbre.MySpeakListFragment this$0;

    public MySpeakListFragment$setupRecyclerView$2(com.yunke.home.ui.timbre.MySpeakListFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.api.home.model.SpeakInfo) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.home.model.SpeakInfo p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "speakInfo");
        if (!kotlin.text.t.u(p3.getState(), "unknown", 1)) {
            com.yunke.home.ui.timbre.TrialListeningActivity$Companion v4_1 = p3.getDemoUrl();
            if ((v4_1 != null) && (!kotlin.text.StringsKt__StringsKt.W(v4_1))) {
                android.content.Context v2_2 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
                com.yunke.home.ui.timbre.TrialListeningActivity.Companion.start(v2_2, p3, 1);
                return;
            } else {
                android.content.Context v2_4 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "requireContext(...)");
                com.yunke.home.ui.timbre.RecordSoundActivity.Companion.start(v2_4, p3);
                return;
            }
        } else {
            android.content.Context v2_6 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "requireContext(...)");
            com.yunke.home.ui.timbre.RecordSoundActivity.Companion.start(v2_6, p3);
            return;
        }
    }
}
