package com.lynx.tasm.image.b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.Log;
import com.lynx.tasm.base.LLog;

/* compiled from: PreTransform.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e extends com.lynx.tasm.image.e {
    public e(com.lynx.tasm.image.e eVar) {
        super(eVar);
    }

    @Override // com.lynx.tasm.image.e
    public void b(Canvas canvas, com.lynx.d.b<Bitmap> bVar, com.lynx.tasm.image.c cVar) {
        int m;
        int n;
        try {
            cVar = cVar.clone();
        } catch (CloneNotSupportedException unused) {
            LLog.d("Image", "clone failed!");
        }
        try {
            int[] b = cVar.b();
            int k = b == null ? cVar.k() : cVar.k() + b[0];
            int l = b == null ? cVar.l() : cVar.l() + b[1];
            if (b == null) {
                m = cVar.m();
            } else {
                m = cVar.m() + b[2];
            }
            if (b == null) {
                n = cVar.n();
            } else {
                n = b[3] + cVar.n();
            }
            cVar.a(Math.max(k, 0));
            cVar.b(Math.max(l, 0));
            cVar.c(Math.max(m, 0));
            cVar.d(Math.max(n, 0));
            super.b(canvas, bVar, cVar);
        } catch (Throwable th) {
            LLog.e("LynxImage", "process failed:" + Log.getStackTraceString(th));
        }
    }
}
