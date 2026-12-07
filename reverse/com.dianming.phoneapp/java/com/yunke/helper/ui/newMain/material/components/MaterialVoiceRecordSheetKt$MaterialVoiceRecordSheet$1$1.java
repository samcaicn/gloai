package com.yunke.helper.ui.newMain.material.components;
public final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$1$1 implements com.yunke.helper.utils.AudioRecorderHelper$OnRecordingListener {
    final synthetic androidx.compose.runtime.MutableState a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic androidx.compose.runtime.MutableState c;

    MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$1$1(androidx.compose.runtime.MutableState p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(boolean p6)
    {
        if (com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$4(this.a) == com.yunke.helper.ui.newMain.material.components.VoicePhase.b) {
            long v1_0;
            com.yunke.helper.ui.newMain.material.components.VoicePhase v0_3 = this.c;
            if (p6 == null) {
                v1_0 = (System.currentTimeMillis() - com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$22(this.b));
            } else {
                v1_0 = 60000;
            }
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$8(v0_3, v1_0);
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$5(this.a, com.yunke.helper.ui.newMain.material.components.VoicePhase.c);
        }
        return;
    }
}
