package com.lynx.tasm.image;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: ImageProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class e {
    private final e a;
    private int b;
    private boolean c;

    public void c() {
    }

    public e(e eVar) {
        this.a = eVar;
    }

    public final void a(Canvas canvas, com.lynx.d.b<Bitmap> bVar, c cVar) {
        if (this.c) {
            return;
        }
        this.b++;
        b(canvas, bVar, cVar);
    }

    public void b(Canvas canvas, com.lynx.d.b<Bitmap> bVar, c cVar) {
        e eVar = this.a;
        if (eVar == null) {
            return;
        }
        eVar.a(canvas, bVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        if (this.c) {
            return;
        }
        this.b = 0;
        e eVar = this.a;
        if (eVar == null) {
            return;
        }
        eVar.a();
    }

    public final void b() {
        if (this.c) {
            return;
        }
        e eVar = this.a;
        if (eVar != null) {
            eVar.b();
        }
        c();
        this.c = true;
    }
}
