package com.tencent.liteav.audio.earmonitor;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.audio.earmonitor.a.b.a.c;
import com.tencent.liteav.audio.earmonitor.a.b.a.d;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.s;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a extends SystemAudioKit implements com.tencent.liteav.audio.earmonitor.a.b.a.e, s.a {
    private static final int a = (int) TimeUnit.SECONDS.toMillis(1);
    private final Context b;
    private final Handler c;
    private com.tencent.liteav.audio.earmonitor.a.b.a.d d;
    private com.tencent.liteav.audio.earmonitor.a.b.a.c e;
    private s f;
    private boolean g;
    private boolean h;
    private boolean i;

    public a(long j, Context context) {
        super(j);
        this.c = new Handler(Looper.getMainLooper());
        this.g = false;
        this.h = false;
        this.i = false;
        this.b = context.getApplicationContext();
    }

    public static /* synthetic */ void b(a aVar, int i) {
        if (aVar.e == null) {
            return;
        }
        if (aVar.e.a(c.a.CMD_SET_VOCAL_VOLUME_BASE, com.tencent.liteav.base.util.g.a(i, 0, 100)) != 0) {
            aVar.notifySystemError(aVar);
        }
    }

    public static /* synthetic */ void c(a aVar) {
        com.tencent.liteav.audio.earmonitor.a.b.a.c cVar = aVar.e;
        if (cVar != null) {
            cVar.a();
            aVar.e = null;
        }
        com.tencent.liteav.audio.earmonitor.a.b.a.d dVar = aVar.d;
        if (dVar != null) {
            dVar.b();
            aVar.d = null;
        }
        aVar.g = false;
    }

    public static /* synthetic */ void d(a aVar) {
        if (aVar.d != null) {
            return;
        }
        aVar.g = true;
        com.tencent.liteav.audio.earmonitor.a.b.a.d dVar = new com.tencent.liteav.audio.earmonitor.a.b.a.d(aVar.b, aVar);
        aVar.d = dVar;
        dVar.a();
    }

    @Override // com.tencent.liteav.audio.earmonitor.a.b.a.e
    public final void a(int i) {
        a(g.a(this, i));
    }

    @Override // com.tencent.liteav.audio.earmonitor.SystemAudioKit
    public final void initialize() {
        a(b.a(this));
    }

    @Override // com.tencent.liteav.base.util.s.a
    public final void onTimeout() {
        boolean z = LiteavSystemInfo.getAppBackgroundState() == 1;
        if (this.i && this.h && !z) {
            LiteavLog.i("HwSystemAudioKit", "app return to foreground.");
            b();
            a();
        } else if (z && !this.h) {
            LiteavLog.i("HwSystemAudioKit", "app has gone to background.");
        }
        this.h = z;
    }

    @Override // com.tencent.liteav.audio.earmonitor.SystemAudioKit
    public final void setEarMonitoringVolume(int i) {
        a(f.a(this, i));
    }

    @Override // com.tencent.liteav.audio.earmonitor.SystemAudioKit
    public final void startEarMonitoring() {
        a(d.a(this));
    }

    @Override // com.tencent.liteav.audio.earmonitor.SystemAudioKit
    public final void stopEarMonitoring() {
        a(e.a(this));
    }

    @Override // com.tencent.liteav.audio.earmonitor.SystemAudioKit
    public final void terminate() {
        a(c.a(this));
    }

    private void a() {
        com.tencent.liteav.audio.earmonitor.a.b.a.c cVar = this.e;
        if (cVar == null) {
            return;
        }
        int a2 = cVar.a(true);
        if (a2 != 0 && a2 != 1805) {
            notifySystemError(this);
        } else {
            this.i = true;
        }
    }

    private void b() {
        com.tencent.liteav.audio.earmonitor.a.b.a.c cVar = this.e;
        if (cVar == null) {
            return;
        }
        cVar.a(false);
        this.i = false;
    }

    private void a(Runnable runnable) {
        if (Looper.myLooper() == this.c.getLooper()) {
            runnable.run();
        } else {
            this.c.post(runnable);
        }
    }

    public static /* synthetic */ void b(a aVar) {
        if (aVar.f == null) {
            s sVar = new s(Looper.getMainLooper(), aVar);
            aVar.f = sVar;
            sVar.a(0, a);
        }
        aVar.a();
    }

    public static /* synthetic */ void a(a aVar, int i) {
        LiteavLog.i("HwSystemAudioKit", "on audio kit callback: %d", Integer.valueOf(i));
        if (i != 0) {
            if (i != 2 && i != 4 && i != 5 && i != 6 && i != 7) {
                switch (i) {
                    case 1000:
                        aVar.notifyEarMonitoringInitialized(aVar, true);
                        return;
                    case 1001:
                    case 1002:
                    case 1003:
                        break;
                    default:
                        return;
                }
            }
            if (aVar.g) {
                aVar.g = false;
                aVar.notifyEarMonitoringInitialized(aVar, false);
                return;
            } else {
                aVar.notifySystemError(aVar);
                return;
            }
        }
        aVar.g = false;
        com.tencent.liteav.audio.earmonitor.a.b.a.d dVar = aVar.d;
        if (dVar != null) {
            d.a aVar2 = d.a.HWAUDIO_FEATURE_KARAOKE;
            if (dVar.a(aVar2)) {
                aVar.e = (com.tencent.liteav.audio.earmonitor.a.b.a.c) aVar.d.b(aVar2);
                return;
            }
        }
        aVar.notifyEarMonitoringInitialized(aVar, false);
    }

    public static /* synthetic */ void a(a aVar) {
        s sVar = aVar.f;
        if (sVar != null) {
            sVar.a();
            aVar.f = null;
        }
        aVar.b();
    }
}
