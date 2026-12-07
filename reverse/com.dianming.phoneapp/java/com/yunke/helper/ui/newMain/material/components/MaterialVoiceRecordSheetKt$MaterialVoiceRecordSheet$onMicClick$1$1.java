package com.yunke.helper.ui.newMain.material.components;
public final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1$1 implements com.hjq.permissions.e {
    final synthetic java.io.File a;
    final synthetic com.yunke.helper.utils.AudioRecorderHelper b;
    final synthetic androidx.compose.runtime.MutableState c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;
    final synthetic android.app.Activity f;
    final synthetic kotlin.jvm.functions.Function1 g;

    MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onMicClick$1$1(java.io.File p1, com.yunke.helper.utils.AudioRecorderHelper p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.MutableState p4, androidx.compose.runtime.MutableState p5, android.app.Activity p6, kotlin.jvm.functions.Function1 p7)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        return;
    }

    public void a(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        super.a(p2, p3);
        if (p3 == null) {
            this.g.invoke("未授予麦克风权限，无法录音");
            return;
        } else {
            com.hjq.permissions.g0.y(this.f, p2);
            return;
        }
    }

    public void b(java.util.List p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "permissions");
        if (p4 != null) {
            this.a.delete();
            this.b.f();
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$23(this.c, System.currentTimeMillis());
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$8(this.d, 0);
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$5(this.e, com.yunke.helper.ui.newMain.material.components.VoicePhase.b);
            return;
        } else {
            return;
        }
    }
}
