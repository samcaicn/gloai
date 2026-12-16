package org.chromium.net;

import J.N;
import WV.AbstractC0721ah;
import WV.CJ;
import WV.DJ;
import WV.EJ;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ProxyChangeListener {
    public final Looper a;
    public final Handler b;
    public long c;
    public ProxyReceiver d;
    public CJ e;

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public class ProxyReceiver extends BroadcastReceiver {
        public static final /* synthetic */ int b = 0;

        public ProxyReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.PROXY_CHANGE".equals(intent.getAction())) {
                DJ dj = new DJ(1, intent, this);
                ProxyChangeListener proxyChangeListener = ProxyChangeListener.this;
                if (proxyChangeListener.a == Looper.myLooper()) {
                    dj.run();
                } else {
                    proxyChangeListener.b.post(dj);
                }
            }
        }
    }

    public ProxyChangeListener() {
        Looper myLooper = Looper.myLooper();
        this.a = myLooper;
        this.b = new Handler(myLooper);
    }

    public static ProxyChangeListener create() {
        return new ProxyChangeListener();
    }

    public static String getProperty(String str) {
        return System.getProperty(str);
    }

    public final void a(EJ ej) {
        long j = this.c;
        if (j == 0) {
            return;
        }
        if (ej != null) {
            N.VIJOOOO(0, ej.b, j, this, ej.a, ej.c, ej.d);
        } else {
            N.VJO(134, j, this);
        }
    }

    public final void b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PROXY_CHANGE");
        this.d = new ProxyReceiver();
        if (!AbstractC0721ah.b()) {
            AbstractC0721ah.a.registerReceiver(this.d, new IntentFilter(), null, null, 4);
        }
        CJ cj = new CJ(this);
        this.e = cj;
        AbstractC0721ah.c(AbstractC0721ah.a, cj, intentFilter);
    }

    public final void start(long j) {
        TraceEvent i = TraceEvent.i("ProxyChangeListener.start", null);
        try {
            this.c = j;
            b();
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    public final void stop() {
        this.c = 0L;
        AbstractC0721ah.a.unregisterReceiver(this.d);
        CJ cj = this.e;
        if (cj != null) {
            AbstractC0721ah.a.unregisterReceiver(cj);
        }
        this.d = null;
        this.e = null;
    }
}
