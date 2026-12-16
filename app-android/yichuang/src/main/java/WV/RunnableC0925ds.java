package WV;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.Collections;
import java.util.Set;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ds, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0925ds implements Runnable {
    public final /* synthetic */ ConnectionResult a;
    public final /* synthetic */ C0990es b;

    public RunnableC0925ds(C0990es c0990es, ConnectionResult connectionResult) {
        this.a = connectionResult;
        this.b = c0990es;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Set set;
        InterfaceC0862ct interfaceC0862ct;
        C0990es c0990es = this.b;
        C0797bs c0797bs = (C0797bs) c0990es.f.j.get(c0990es.b);
        if (c0797bs != null) {
            ConnectionResult connectionResult = this.a;
            if (connectionResult.b == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                c0990es.e = true;
                A2 a2 = c0990es.a;
                if (a2.a()) {
                    if (c0990es.e && (interfaceC0862ct = c0990es.c) != null) {
                        ((com.google.android.gms.common.internal.a) a2).k(interfaceC0862ct, c0990es.d);
                        return;
                    }
                    return;
                }
                try {
                    com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) a2;
                    if (aVar.a()) {
                        set = aVar.x;
                    } else {
                        set = Collections.EMPTY_SET;
                    }
                    ((com.google.android.gms.common.internal.a) a2).k(null, set);
                    return;
                } catch (SecurityException e) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
                    ((com.google.android.gms.common.internal.a) a2).g("Failed to get service from broker.");
                    c0797bs.i(new ConnectionResult(10), null);
                    return;
                }
            }
            c0797bs.i(connectionResult, null);
        }
    }
}
