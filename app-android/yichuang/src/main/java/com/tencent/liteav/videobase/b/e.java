package com.tencent.liteav.videobase.b;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.opengl.EGLContext;
import android.opengl.EGLExt;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.j;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class e {
    private static final j b = new j();
    private static final AtomicInteger c = new AtomicInteger();
    public Object a;
    private boolean d = false;
    private h<?> e;

    @SuppressLint({"NewApi"})
    public final void a(Object obj, Surface surface, int i, int i2) {
        this.d = surface == null;
        if (obj == null) {
            if (LiteavSystemInfo.getSystemOSVersionInt() >= 17) {
                this.e = b.a((EGLContext) null, surface, i, i2);
            } else {
                this.e = a.a((javax.microedition.khronos.egl.EGLContext) null, surface, i, i2);
            }
        } else if (obj instanceof javax.microedition.khronos.egl.EGLContext) {
            this.e = a.a((javax.microedition.khronos.egl.EGLContext) obj, surface, i, i2);
        } else if (LiteavSystemInfo.getSystemOSVersionInt() >= 17 && (obj instanceof EGLContext)) {
            this.e = b.a((EGLContext) obj, surface, i, i2);
        } else {
            throw new g(0, "sharedContext isn't EGLContext");
        }
        this.a = obj;
        c.incrementAndGet();
        LiteavLog.i("EGLCore", "EGLCore created in thread " + Thread.currentThread().getId() + ", sharedContext: " + obj + ", Surface: " + surface + ", width: " + i + ", height:" + i2);
    }

    public final void b() {
        h<?> hVar = this.e;
        if (hVar != null) {
            hVar.a();
        }
    }

    public final Object c() {
        h<?> hVar = this.e;
        if (hVar == null) {
            return null;
        }
        return hVar.e();
    }

    public static /* synthetic */ void b(@Nullable e eVar) {
        try {
            h<?> hVar = eVar.e;
            if (hVar != null) {
                hVar.c();
                eVar.e = null;
            }
            eVar.a = null;
            c.decrementAndGet();
            LiteavLog.i("EGLCore", "EGLCore destroy success. ".concat(String.valueOf(eVar)));
        } catch (g e) {
            LiteavLog.e("EGLCore", "EGLCore destroy failed.", e);
        }
    }

    public final void a() {
        h<?> hVar = this.e;
        if (hVar != null) {
            hVar.b();
        }
    }

    @TargetApi(18)
    public final void a(long j) {
        h<?> hVar = this.e;
        if (hVar == null || !(hVar instanceof b)) {
            return;
        }
        b bVar = (b) hVar;
        EGLExt.eglPresentationTimeANDROID(bVar.a, bVar.b, j);
    }

    public static void a(@Nullable e eVar) {
        if (eVar == null) {
            return;
        }
        h<?> hVar = eVar.e;
        if (hVar != null) {
            hVar.d();
        }
        Runnable a = f.a(eVar);
        if (!eVar.d) {
            a.run();
        } else {
            b.a(a, 100L);
        }
    }
}
