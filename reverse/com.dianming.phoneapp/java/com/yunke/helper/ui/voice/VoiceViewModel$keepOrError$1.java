package com.yunke.helper.ui.voice;
final class VoiceViewModel$keepOrError$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.voice.VoiceViewModel$keepOrError$1 a;

    static VoiceViewModel$keepOrError$1()
    {
        com.yunke.helper.ui.voice.VoiceViewModel$keepOrError$1.a = new com.yunke.helper.ui.voice.VoiceViewModel$keepOrError$1();
        return;
    }

    VoiceViewModel$keepOrError$1()
    {
        super(1);
        return;
    }

    public final com.yunke.helper.ui.voice.VoiceListState a(com.yunke.helper.ui.voice.VoiceListState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "cur");
        if (!(p2 instanceof com.yunke.helper.ui.voice.VoiceListState$Content)) {
            return new com.yunke.helper.ui.voice.VoiceListState$Error("网络异常,稍后重试");
        } else {
            return p2;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.ui.voice.VoiceListState) p1));
    }
}
