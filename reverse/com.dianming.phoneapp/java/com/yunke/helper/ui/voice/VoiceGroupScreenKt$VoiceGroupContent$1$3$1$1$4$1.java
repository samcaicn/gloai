package com.yunke.helper.ui.voice;
final class VoiceGroupScreenKt$VoiceGroupContent$1$3$1$1$4$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function1 a;

    VoiceGroupScreenKt$VoiceGroupContent$1$3$1$1$4$1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(com.yunke.helper.ui.voice.VoiceTab p3, com.yunke.helper.ui.voice.VoiceUiModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        this.a.invoke(new com.yunke.helper.ui.voice.VoiceViewModel$Intent$ToTextClick(p3, p4));
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((com.yunke.helper.ui.voice.VoiceTab) p1), ((com.yunke.helper.ui.voice.VoiceUiModel) p2));
        return kotlin.Unit.INSTANCE;
    }
}
