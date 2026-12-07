package com.yunke.helper.ui.newMain.material.components;
final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic android.content.Context a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic com.yunke.helper.utils.AudioRecorderHelper c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic java.io.File e;
    final synthetic androidx.compose.runtime.MutableState f;
    final synthetic androidx.compose.runtime.MutableState g;

    MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1(android.content.Context p1, kotlin.jvm.functions.Function1 p2, com.yunke.helper.utils.AudioRecorderHelper p3, androidx.compose.runtime.MutableState p4, java.io.File p5, androidx.compose.runtime.MutableState p6, androidx.compose.runtime.MutableState p7)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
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
        com.hjq.permissions.g0 v0_8 = com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1$WhenMappings.a[com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$4(this.d).ordinal()];
        String[] v1_1 = 0;
        if (v0_8 == 1) {
            com.hjq.permissions.g0 v0_1 = this.a;
            if ((v0_1 instanceof android.app.Activity)) {
                v1_1 = ((android.app.Activity) v0_1);
            }
            android.app.Activity v8 = v1_1;
            if (v8 != null) {
                com.hjq.permissions.g0.a0(v8).q(new String[] {"android.permission.RECORD_AUDIO"})).s(new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1$1(this.e, this.c, this.f, this.g, this.d, v8, this.b));
                return;
            } else {
                this.b.invoke("无法启动录音");
                return;
            }
        } else {
            if (v0_8 == 2) {
                com.yunke.helper.utils.AudioRecorderHelper.i(this.c, 0, 1, 0);
                return;
            } else {
                return;
            }
        }
    }
}
