package com.yunke.home.ui.timbre;
final class MySpeakListFragment$showTimbreMoreDialog$dialog$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.api.home.model.SpeakInfo $speakInfo;
    final synthetic com.yunke.home.ui.timbre.MySpeakListFragment this$0;

    public MySpeakListFragment$showTimbreMoreDialog$dialog$1(com.yunke.home.ui.timbre.MySpeakListFragment p1, com.yunke.api.home.model.SpeakInfo p2)
    {
        this.this$0 = p1;
        this.$speakInfo = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.timbre.TimbreMoreBottomDialog$Action p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "action");
        com.yunke.home.ui.timbre.RecordSoundActivity$Companion v3_6 = com.yunke.home.ui.timbre.MySpeakListFragment$showTimbreMoreDialog$dialog$1$a.a[p3.ordinal()];
        if (v3_6 == 1) {
            com.yunke.home.ui.timbre.MySpeakListFragment.E(this.this$0, this.$speakInfo);
            return;
        } else {
            if (v3_6 == 2) {
                if (this.$speakInfo.getAvailableTrainingTimes() > 0) {
                    android.content.Context v1_1 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
                    com.yunke.home.ui.timbre.RecordSoundActivity.Companion.start(v1_1, this.$speakInfo);
                    return;
                } else {
                    com.yunke.api.home.model.SpeakInfo v2_3 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
                    com.android.lib.base.utils.l.a.c(v2_3, com.yunke.home.R$string.regenerate_remain_point_insufficient);
                    return;
                }
            } else {
                return;
            }
        }
    }
}
