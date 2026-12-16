package com.tencent.liteav.videobase.b;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.utils.OpenGlUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class d implements Runnable {
    private final c a;

    private d(c cVar) {
        this.a = cVar;
    }

    public static Runnable a(c cVar) {
        return new d(cVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar = this.a;
        e eVar = cVar.c;
        if (eVar != null) {
            try {
                eVar.a();
                OpenGlUtils.deleteShaderId(cVar.a.getAndSet(-1));
            } catch (g e) {
                LiteavLog.i("EGLContextChecker", "release EGLCore failed.", e);
            }
            e.a(cVar.c);
            cVar.c = null;
        }
    }
}
