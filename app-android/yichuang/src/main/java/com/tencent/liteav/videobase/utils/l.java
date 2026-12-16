package com.tencent.liteav.videobase.utils;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.base.TakeSnapshotListener;
import com.tencent.liteav.videobase.frame.PixelFrame;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class l {
    public TakeSnapshotListener a;
    private final String b;
    private com.tencent.liteav.videobase.frame.j c;
    private com.tencent.liteav.videobase.frame.e d;
    private ExecutorService g;
    private boolean e = false;
    private final com.tencent.liteav.videobase.frame.c f = new com.tencent.liteav.videobase.frame.c();
    private int h = 0;
    private int i = 0;

    public l(String str) {
        this.b = "SnapshotTaker_" + str + "_" + hashCode();
    }

    public final void a(com.tencent.liteav.videobase.frame.e eVar) {
        LiteavLog.i(this.b, "initialize");
        if (this.d == null) {
            this.d = new com.tencent.liteav.videobase.frame.e();
            this.e = true;
        } else {
            this.d = eVar;
        }
        if (this.g == null) {
            this.g = new ThreadPoolExecutor(0, 1, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
        this.f.a();
        if (this.h == 0 || this.i == 0 || this.c != null) {
            return;
        }
        this.c = new com.tencent.liteav.videobase.frame.j(this.h, this.i);
    }

    public final void a(int i, int i2) {
        if (i == this.h && i2 == this.i) {
            return;
        }
        LiteavLog.i(this.b, "setSize width=" + i + ", height=" + i2);
        com.tencent.liteav.videobase.frame.j jVar = this.c;
        if (jVar != null) {
            jVar.a();
            this.c = null;
        }
        this.c = new com.tencent.liteav.videobase.frame.j(i, i2);
        this.h = i;
        this.i = i2;
    }

    public final void a() {
        LiteavLog.i(this.b, "uninitialize");
        TakeSnapshotListener takeSnapshotListener = this.a;
        if (takeSnapshotListener != null) {
            takeSnapshotListener.onComplete(null);
            this.a = null;
        }
        com.tencent.liteav.videobase.frame.e eVar = this.d;
        if (eVar != null && this.e) {
            eVar.a();
            this.d.b();
            this.d = null;
            this.e = false;
        }
        ExecutorService executorService = this.g;
        if (executorService != null) {
            executorService.shutdown();
            this.g = null;
        }
        com.tencent.liteav.videobase.frame.j jVar = this.c;
        if (jVar != null) {
            jVar.a();
            this.c = null;
        }
        this.f.d();
    }

    public final void a(PixelFrame pixelFrame) {
        int i;
        com.tencent.liteav.videobase.frame.e eVar;
        if (this.a == null || pixelFrame == null) {
            return;
        }
        int i2 = this.h;
        if (i2 != 0 && (i = this.i) != 0) {
            if (this.c != null && (eVar = this.d) != null) {
                com.tencent.liteav.videobase.frame.d a = eVar.a(i2, i);
                this.c.a(pixelFrame, GLConstants.GLScaleType.CENTER_CROP, a);
                this.f.a(a.a());
                this.f.b();
                int i3 = this.h;
                int i4 = this.i;
                TakeSnapshotListener takeSnapshotListener = this.a;
                if (takeSnapshotListener != null && this.g != null) {
                    ByteBuffer order = ByteBuffer.allocateDirect(i3 * i4 * 4).order(ByteOrder.nativeOrder());
                    order.position(0);
                    OpenGlUtils.readPixels(0, 0, i3, i4, order);
                    try {
                        this.g.execute(m.a(order, i3, i4, takeSnapshotListener));
                    } catch (Exception e) {
                        LiteavLog.w(this.b, "mExecutorService execute exception: " + e.toString());
                        takeSnapshotListener.onComplete(null);
                    }
                } else {
                    LiteavLog.i(this.b, "snapshot listener = " + takeSnapshotListener + ", mExecutorService = " + this.g);
                }
                this.a = null;
                OpenGlUtils.bindFramebuffer(36160, 0);
                this.f.c();
                a.release();
                return;
            }
            LiteavLog.w(this.b, "snapshot:  mGLTexturePool= " + this.d + ", mPixelFrameRender = " + this.d);
            return;
        }
        LiteavLog.w(this.b, "snapshot when surface height or width is zero!");
    }
}
