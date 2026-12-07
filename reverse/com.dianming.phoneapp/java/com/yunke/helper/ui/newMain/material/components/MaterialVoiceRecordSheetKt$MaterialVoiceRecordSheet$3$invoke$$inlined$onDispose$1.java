package com.yunke.helper.ui.newMain.material.components;
public final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$3$invoke$$inlined$onDispose$1 implements androidx.compose.runtime.DisposableEffectResult {
    final synthetic com.yunke.helper.utils.AudioRecorderHelper a;
    final synthetic com.yunke.helper.utils.AudioPlayerHelper b;
    final synthetic java.io.File c;
    final synthetic androidx.compose.runtime.MutableState d;

    public MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$3$invoke$$inlined$onDispose$1(com.yunke.helper.utils.AudioRecorderHelper p1, com.yunke.helper.utils.AudioPlayerHelper p2, java.io.File p3, androidx.compose.runtime.MutableState p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void dispose()
    {
        if (this.a.e()) {
            com.yunke.helper.utils.AudioRecorderHelper.i(this.a, 0, 1, 0);
        }
        this.b.t();
        if ((!com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$19(this.d)) && (this.c.exists())) {
            this.c.delete();
        }
        return;
    }
}
