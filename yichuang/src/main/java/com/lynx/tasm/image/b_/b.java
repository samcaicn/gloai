package com.lynx.tasm.image.b_;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.lynx.b.h;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.image.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FilterImageProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends com.lynx.tasm.image.e {
    private final Paint a;
    private final Paint b;

    public b(com.lynx.tasm.image.e eVar) {
        super(eVar);
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint.setFlags(3);
        paint2.setFilterBitmap(true);
    }

    @Override // com.lynx.tasm.image.e
    public void b(Canvas canvas, com.lynx.d.b<Bitmap> bVar, com.lynx.tasm.image.c cVar) {
        TraceEvent.a("image.FilterImageProcessor.onProcess");
        com.lynx.d.b<Bitmap> bVar2 = null;
        try {
            c.a o = cVar.o();
            if (o != null && ZeusTransformUtils.instanceOf(canvas, com.lynx.tasm.image.a_.class)) {
                int i = cVar.i();
                int j = cVar.j();
                if ((i - cVar.c()) - cVar.e() > 0 && (j - cVar.d()) - cVar.f() > 0) {
                    bVar2 = a(i, j, ((Bitmap) ZeusTransformUtils.preCheckCast(bVar.c(), Bitmap.class, "com.byted.broadcast.lite")).getConfig());
                    if (bVar2 == null) {
                        super.b(canvas, bVar, cVar);
                        LLog.e("FilterImage", "create soft bitmap failed!");
                        return;
                    }
                    ((Bitmap) ZeusTransformUtils.preCheckCast(bVar2.c(), Bitmap.class, "com.byted.broadcast.lite")).eraseColor(0);
                    super.b(new com.lynx.tasm.image.a((Bitmap) ZeusTransformUtils.preCheckCast(bVar2.c(), Bitmap.class, "com.byted.broadcast.lite")), bVar, cVar);
                    this.a.setColorFilter(new PorterDuffColorFilter(o.c(), PorterDuff.Mode.SRC_IN));
                    canvas.drawBitmap((Bitmap) ZeusTransformUtils.preCheckCast(bVar2.c(), Bitmap.class, "com.byted.broadcast.lite"), o.a(), o.b(), this.a);
                    try {
                        h.d().blur(((com.lynx.tasm.image.a) ZeusTransformUtils.preCheckCast(canvas, com.lynx.tasm.image.a_.class, "com.byted.broadcast.lite")).a(), (int) ((o.d() * ((com.lynx.tasm.image.a) ZeusTransformUtils.preCheckCast(canvas, com.lynx.tasm.image.a_.class, "com.byted.broadcast.lite")).b()) + 0.5f));
                    } catch (Exception e2) {
                        LLog.e("LynxImage", "blur failed:" + e2.getMessage());
                    }
                    canvas.drawBitmap((Bitmap) ZeusTransformUtils.preCheckCast(bVar2.c(), Bitmap.class, "com.byted.broadcast.lite"), 0.0f, 0.0f, this.b);
                    if (bVar2 != null) {
                        bVar2.d();
                    }
                    TraceEvent.b("image.FilterImageProcessor.onProcess");
                    return;
                }
                super.b(canvas, bVar, cVar);
                TraceEvent.b("image.FilterImageProcessor.onProcess");
                return;
            }
            super.b(canvas, bVar, cVar);
            TraceEvent.b("image.FilterImageProcessor.onProcess");
        } finally {
            if (bVar2 != null) {
                bVar2.d();
            }
            TraceEvent.b("image.FilterImageProcessor.onProcess");
        }
    }

    private com.lynx.d.b<Bitmap> a(int i, int i2, Bitmap.Config config) {
        return h.b().require(i, i2, config);
    }
}
