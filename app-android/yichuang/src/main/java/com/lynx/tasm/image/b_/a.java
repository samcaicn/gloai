package com.lynx.tasm.image.b_;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.lynx.b.h;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BlurImageProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends com.lynx.tasm.image.e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public a(com.lynx.tasm.image.e eVar) {
        super(eVar);
    }

    @Override // com.lynx.tasm.image.e
    public void b(Canvas canvas, com.lynx.d.b<Bitmap> bVar, com.lynx.tasm.image.c cVar) {
        int h = cVar.h();
        if (h <= 0) {
            super.b(canvas, bVar, cVar);
            return;
        }
        if (ZeusTransformUtils.instanceOf(canvas, com.lynx.tasm.image.a_.class)) {
            super.b(canvas, bVar, cVar);
            com.lynx.tasm.image.a aVar = (com.lynx.tasm.image.a) ZeusTransformUtils.preCheckCast(canvas, com.lynx.tasm.image.a_.class, "com.byted.broadcast.lite");
            try {
                h.d().blur(aVar.a(), (int) ((h * aVar.b()) + 0.5f));
                return;
            } catch (Exception e2) {
                LLog.e("LynxImage", "blur failed:" + e2.getMessage());
                return;
            }
        }
        super.b(canvas, bVar, cVar);
    }
}
