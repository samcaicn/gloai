package com.yunke.helper.ui.voice;
final class VoiceViewModel$loadMore$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel a;
    final synthetic java.util.List b;

    VoiceViewModel$loadMore$2$1(com.yunke.helper.ui.voice.VoiceViewModel p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final com.yunke.helper.ui.voice.VoiceListState a(com.yunke.helper.ui.voice.VoiceListState p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "state");
        if (!(p4 instanceof com.yunke.helper.ui.voice.VoiceListState$Content)) {
            return p4;
        } else {
            int v0_2;
            java.util.List v4_3 = ((com.yunke.helper.ui.voice.VoiceListState$Content) p4).f();
            int v0_1 = ((com.yunke.helper.ui.voice.VoiceUiModel) kotlin.collections.CollectionsKt.lastOrNull(v4_3));
            if (v0_1 == 0) {
                v0_2 = 0;
            } else {
                v0_2 = v0_1.s();
            }
            int v0_7;
            java.util.List v4_1 = kotlin.collections.CollectionsKt.plus(v4_3, com.yunke.helper.ui.voice.VoiceViewModel.j(this.a, this.b, v0_2));
            if (this.b.size() >= com.yunke.helper.ui.voice.VoiceViewModel.e(this.a)) {
                v0_7 = 0;
            } else {
                v0_7 = 1;
            }
            return new com.yunke.helper.ui.voice.VoiceListState$Content(v4_1, v0_7);
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.ui.voice.VoiceListState) p1));
    }
}
