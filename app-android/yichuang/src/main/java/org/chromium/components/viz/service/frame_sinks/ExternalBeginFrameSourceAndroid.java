package org.chromium.components.viz.service.frame_sinks;

import J.N;
import android.view.Choreographer;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ExternalBeginFrameSourceAndroid implements Choreographer.FrameCallback {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public final Choreographer f;
    public long g;
    public final long h;
    public boolean i;

    public ExternalBeginFrameSourceAndroid(long j, float f) {
        updateRefreshRate(f);
        this.f = Choreographer.getInstance();
        this.g = System.nanoTime();
        this.h = j;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        ExternalBeginFrameSourceAndroid externalBeginFrameSourceAndroid;
        Throwable th;
        TraceEvent.a("VSync", null);
        try {
            if (this.d) {
                try {
                    if (this.a) {
                        long j2 = j - this.g;
                        this.c = this.c + (((float) (j2 - r5)) * 0.1f);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    externalBeginFrameSourceAndroid = this;
                    externalBeginFrameSourceAndroid.b = false;
                    TraceEvent.b("VSync");
                    throw th;
                }
            }
            this.g = j;
            this.b = true;
            this.e = false;
            if (!this.i) {
                this.b = false;
            } else {
                externalBeginFrameSourceAndroid = this;
                try {
                    N.VJJJO(0, this.h, j / 1000, this.c / 1000, externalBeginFrameSourceAndroid);
                    try {
                        if (!externalBeginFrameSourceAndroid.e) {
                            externalBeginFrameSourceAndroid.e = true;
                            externalBeginFrameSourceAndroid.a = externalBeginFrameSourceAndroid.b;
                            externalBeginFrameSourceAndroid.f.postFrameCallback(externalBeginFrameSourceAndroid);
                        }
                        externalBeginFrameSourceAndroid.b = false;
                    } catch (Throwable th3) {
                        th = th3;
                        externalBeginFrameSourceAndroid.b = false;
                        TraceEvent.b("VSync");
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    externalBeginFrameSourceAndroid.b = false;
                    TraceEvent.b("VSync");
                    throw th;
                }
            }
            TraceEvent.b("VSync");
        } catch (Throwable th5) {
            th = th5;
            externalBeginFrameSourceAndroid = this;
        }
    }

    public final void setEnabled(boolean z) {
        if (this.i != z) {
            this.i = z;
            if (z && !this.e) {
                this.e = true;
                this.a = this.b;
                this.f.postFrameCallback(this);
            }
        }
    }

    public final void updateRefreshRate(float f) {
        boolean z;
        if (f < 30.0f) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (f <= 0.0f) {
            f = 60.0f;
        }
        this.c = 1.0E9f / f;
    }
}
