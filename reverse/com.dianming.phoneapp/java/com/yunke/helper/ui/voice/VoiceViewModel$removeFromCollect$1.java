package com.yunke.helper.ui.voice;
final class VoiceViewModel$removeFromCollect$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel a;
    final synthetic String b;

    VoiceViewModel$removeFromCollect$1(com.yunke.helper.ui.voice.VoiceViewModel p1, String p2)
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
            java.util.List v0_3 = this.a;
            com.yunke.helper.ui.voice.VoiceListState$Content v1_3 = ((com.yunke.helper.ui.voice.VoiceListState$Content) p7).f();
            String v2 = this.b;
            java.util.ArrayList v3_1 = new java.util.ArrayList();
            com.yunke.helper.ui.voice.VoiceListState$Content v1_0 = v1_3.iterator();
            while (v1_0.hasNext()) {
                Object v4_1 = v1_0.next();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.voice.VoiceUiModel) v4_1).q(), v2)) {
                    v3_1.add(v4_1);
                }
            }
            return new com.yunke.helper.ui.voice.VoiceListState$Content(com.yunke.helper.ui.voice.VoiceViewModel.k(v0_3, v3_1), ((com.yunke.helper.ui.voice.VoiceListState$Content) p7).e());
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.ui.voice.VoiceListState) p1));
    }
}
