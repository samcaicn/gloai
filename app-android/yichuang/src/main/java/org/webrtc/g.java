package org.webrtc;

import android.opengl.GLES20;
import android.util.Log;

/* compiled from: GlShader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g {
    private int a;

    public void a() {
        Log.d("GlShader", "Deleting shader.");
        int i = this.a;
        if (i != -1) {
            GLES20.glDeleteProgram(i);
            this.a = -1;
        }
    }
}
