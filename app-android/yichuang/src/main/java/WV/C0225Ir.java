package WV;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ir, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0225Ir implements Handler.Callback {
    public final /* synthetic */ C0251Jr a;

    public C0225Ir(C0251Jr c0251Jr) {
        this.a = c0251Jr;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                return false;
            }
            synchronized (this.a.a) {
                try {
                    C0173Gr c0173Gr = (C0173Gr) message.obj;
                    ServiceConnectionC0199Hr serviceConnectionC0199Hr = (ServiceConnectionC0199Hr) this.a.a.get(c0173Gr);
                    if (serviceConnectionC0199Hr != null && serviceConnectionC0199Hr.b == 3) {
                        Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(c0173Gr)), new Exception());
                        ComponentName componentName = serviceConnectionC0199Hr.f;
                        if (componentName == null) {
                            c0173Gr.getClass();
                            componentName = null;
                        }
                        if (componentName == null) {
                            c0173Gr.getClass();
                            componentName = new ComponentName("com.google.android.gms", "unknown");
                        }
                        serviceConnectionC0199Hr.onServiceDisconnected(componentName);
                    }
                } finally {
                }
            }
            return true;
        }
        synchronized (this.a.a) {
            try {
                C0173Gr c0173Gr2 = (C0173Gr) message.obj;
                ServiceConnectionC0199Hr serviceConnectionC0199Hr2 = (ServiceConnectionC0199Hr) this.a.a.get(c0173Gr2);
                if (serviceConnectionC0199Hr2 != null && serviceConnectionC0199Hr2.a.isEmpty()) {
                    if (serviceConnectionC0199Hr2.c) {
                        serviceConnectionC0199Hr2.g.c.removeMessages(1, serviceConnectionC0199Hr2.e);
                        C0251Jr c0251Jr = serviceConnectionC0199Hr2.g;
                        c0251Jr.d.b(c0251Jr.b, serviceConnectionC0199Hr2);
                        serviceConnectionC0199Hr2.c = false;
                        serviceConnectionC0199Hr2.b = 2;
                    }
                    this.a.a.remove(c0173Gr2);
                }
            } finally {
            }
        }
        return true;
    }
}
