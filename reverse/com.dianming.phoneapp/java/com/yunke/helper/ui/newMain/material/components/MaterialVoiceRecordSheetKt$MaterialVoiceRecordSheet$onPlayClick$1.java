package com.yunke.helper.ui.newMain.material.components;
final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onPlayClick$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.utils.AudioPlayerHelper a;
    final synthetic java.io.File b;
    final synthetic androidx.compose.runtime.MutableState c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;

    MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onPlayClick$1(com.yunke.helper.utils.AudioPlayerHelper p1, java.io.File p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.MutableState p4, androidx.compose.runtime.MutableState p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        if (!com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$10(this.c)) {
            this.a.l(this.b, new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onPlayClick$1$1(this.c, this.d, this.e));
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$11(this.c, 1);
            return;
        } else {
            this.a.k();
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$11(this.c, 0);
            return;
        }
    }
}
