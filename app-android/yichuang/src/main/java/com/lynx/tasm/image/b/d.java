package com.lynx.tasm.image.b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import com.lynx.tasm.base.TraceEvent;

/* compiled from: MaskImageProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class d extends com.lynx.tasm.image.e {
    private static final PorterDuffXfermode a = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    private final Paint b;
    private final Rect c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(com.lynx.tasm.image.e eVar) {
        super(eVar);
        this.b = new Paint(1);
        this.c = new Rect();
    }

    @Override // com.lynx.tasm.image.e
    public void b(Canvas canvas, com.lynx.d.b<Bitmap> bVar, com.lynx.tasm.image.c cVar) {
        TraceEvent.a("image.MaskImageProcessor.onProcess");
        try {
            com.lynx.tasm.image.a.a r = cVar.r();
            if (r == null) {
                super.b(canvas, bVar, cVar);
                return;
            }
            com.lynx.tasm.behavior.ui.a.a a2 = r.a();
            int i = cVar.i();
            int j = cVar.j();
            int saveLayer = a2 != null ? canvas.saveLayer(0.0f, 0.0f, i, j, null, 31) : 0;
            super.b(canvas, bVar, cVar);
            if (a2 == null) {
                return;
            }
            this.c.right = i;
            this.c.bottom = j;
            a2.setBounds(this.c);
            Shader f2 = a2.f();
            this.b.setXfermode(a);
            this.b.setShader(f2);
            canvas.drawRect(this.c, this.b);
            canvas.restoreToCount(saveLayer);
        } finally {
            TraceEvent.b("image.MaskImageProcessor.onProcess");
        }
    }
}
