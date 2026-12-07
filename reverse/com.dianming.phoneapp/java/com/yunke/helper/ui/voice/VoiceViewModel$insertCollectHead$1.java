package com.yunke.helper.ui.voice;
final class VoiceViewModel$insertCollectHead$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel a;
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel b;

    VoiceViewModel$insertCollectHead$1(com.yunke.helper.ui.voice.VoiceViewModel p1, com.yunke.helper.ui.voice.VoiceUiModel p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final com.yunke.helper.ui.voice.VoiceListState a(com.yunke.helper.ui.voice.VoiceListState p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "state");
        if (!(p7 instanceof com.yunke.helper.ui.voice.VoiceListState$Content)) {
            return p7;
        } else {
            com.yunke.helper.ui.voice.VoiceListState$Content v0_5 = ((com.yunke.helper.ui.voice.VoiceListState$Content) p7).f();
            java.util.List v1_2 = this.b;
            java.util.List v2_0 = new java.util.ArrayList();
            com.yunke.helper.ui.voice.VoiceListState$Content v0_1 = v0_5.iterator();
            while (v0_1.hasNext()) {
                java.util.List v3_3 = v0_1.next();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.voice.VoiceUiModel) v3_3).q(), v1_2.q())) {
                    v2_0.add(v3_3);
                }
            }
            return new com.yunke.helper.ui.voice.VoiceListState$Content(com.yunke.helper.ui.voice.VoiceViewModel.k(this.a, kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.listOf(this.b), v2_0)), ((com.yunke.helper.ui.voice.VoiceListState$Content) p7).e());
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.ui.voice.VoiceListState) p1));
    }
}
