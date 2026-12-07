package com.yunke.helper.ui.voice;
public final class VoiceViewModelKt {

    public static final synthetic com.yunke.helper.ui.voice.VoiceListState access$mapItems(com.yunke.helper.ui.voice.VoiceListState p0, kotlin.jvm.functions.Function1 p1)
    {
        return com.yunke.helper.ui.voice.VoiceViewModelKt.mapItems(p0, p1);
    }

    private static final com.yunke.helper.ui.voice.VoiceListState mapItems(com.yunke.helper.ui.voice.VoiceListState p3, kotlin.jvm.functions.Function1 p4)
    {
        if ((p3 instanceof com.yunke.helper.ui.voice.VoiceListState$Content)) {
            int v0_3 = ((com.yunke.helper.ui.voice.VoiceListState$Content) p3).f();
            java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10));
            int v0_1 = v0_3.iterator();
            while (v0_1.hasNext()) {
                v1_1.add(p4.invoke(v0_1.next()));
            }
            p3 = com.yunke.helper.ui.voice.VoiceListState$Content.d(((com.yunke.helper.ui.voice.VoiceListState$Content) p3), v1_1, 0, 2, 0);
        }
        return p3;
    }

    private static final com.yunke.common.net.request.VoiceBody toBody(com.yunke.helper.ui.voice.VoiceUiModel p8, String p9, int p10)
    {
        int v2_0;
        String v1 = p8.m();
        int v2_2 = kotlin.text.StringsKt.toIntOrNull(p8.t());
        if (v2_2 == 0) {
            v2_0 = 1;
        } else {
            v2_0 = v2_2.intValue();
        }
        return new com.yunke.common.net.request.VoiceBody(v1, v2_0, p8.s(), p8.p(), p9, p8.q(), p10);
    }

    static synthetic com.yunke.common.net.request.VoiceBody toBody$default(com.yunke.helper.ui.voice.VoiceUiModel p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.n();
        }
        if ((p3 & 2) != 0) {
            if (!p0.u()) {
                p2 = 1;
            } else {
                p2 = 2;
            }
        }
        return com.yunke.helper.ui.voice.VoiceViewModelKt.toBody(p0, p1, p2);
    }
}
