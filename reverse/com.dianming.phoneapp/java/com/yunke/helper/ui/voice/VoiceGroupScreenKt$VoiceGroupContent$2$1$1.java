package com.yunke.helper.ui.voice;
final class VoiceGroupScreenKt$VoiceGroupContent$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel b;
    final synthetic androidx.compose.runtime.MutableState c;

    VoiceGroupScreenKt$VoiceGroupContent$2$1$1(kotlin.jvm.functions.Function1 p1, com.yunke.helper.ui.voice.VoiceUiModel p2, androidx.compose.runtime.MutableState p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        this.a.invoke(new com.yunke.helper.ui.voice.VoiceViewModel$Intent$SaveRemark(this.b, p4));
        com.yunke.helper.ui.voice.VoiceGroupScreenKt.access$VoiceGroupContent$lambda$3(this.c, 0);
        return;
    }
}
