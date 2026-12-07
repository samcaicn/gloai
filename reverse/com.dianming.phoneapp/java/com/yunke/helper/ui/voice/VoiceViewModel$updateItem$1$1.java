package com.yunke.helper.ui.voice;
final class VoiceViewModel$updateItem$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function1 b;

    VoiceViewModel$updateItem$1$1(String p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final com.yunke.helper.ui.voice.VoiceUiModel a(com.yunke.helper.ui.voice.VoiceUiModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p3.q(), this.a)) {
            p3 = ((com.yunke.helper.ui.voice.VoiceUiModel) this.b.invoke(p3));
        }
        return p3;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.ui.voice.VoiceUiModel) p1));
    }
}
