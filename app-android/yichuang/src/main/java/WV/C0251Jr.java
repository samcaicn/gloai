package WV;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Jr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0251Jr {
    public static final Object g = new Object();
    public static C0251Jr h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile HandlerC0710aW c;
    public final C2196xg d;
    public final long e;
    public final long f;

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, WV.xg] */
    public C0251Jr(Context context, Looper looper) {
        C0225Ir c0225Ir = new C0225Ir(this);
        this.b = context.getApplicationContext();
        this.c = new HandlerC0710aW(looper, c0225Ir);
        if (C2196xg.b == null) {
            synchronized (C2196xg.a) {
                try {
                    if (C2196xg.b == null) {
                        ?? obj = new Object();
                        new ConcurrentHashMap();
                        C2196xg.b = obj;
                    }
                } finally {
                }
            }
        }
        this.d = C2196xg.b;
        this.e = 5000L;
        this.f = 300000L;
    }

    public final void a(String str, ServiceConnection serviceConnection, boolean z) {
        C0173Gr c0173Gr = new C0173Gr(str, z);
        synchronized (this.a) {
            try {
                ServiceConnectionC0199Hr serviceConnectionC0199Hr = (ServiceConnectionC0199Hr) this.a.get(c0173Gr);
                if (serviceConnectionC0199Hr != null) {
                    if (serviceConnectionC0199Hr.a.containsKey(serviceConnection)) {
                        serviceConnectionC0199Hr.a.remove(serviceConnection);
                        if (serviceConnectionC0199Hr.a.isEmpty()) {
                            this.c.sendMessageDelayed(this.c.obtainMessage(0, c0173Gr), this.e);
                        }
                    } else {
                        throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(String.valueOf(c0173Gr)));
                    }
                } else {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(String.valueOf(c0173Gr)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
