package WV;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC0418Qd implements ServiceConnection {
    public final Context a;
    public final Intent b;
    public final int c;
    public final Handler d;
    public final ExecutorC1235id e;
    public C1426ld f;
    public final String g;
    public boolean h;

    public ServiceConnectionC0418Qd(Context context, Intent intent, int i, Handler handler, ExecutorC1235id executorC1235id, C1426ld c1426ld, String str) {
        this.a = context;
        this.b = intent;
        this.c = i;
        this.d = handler;
        this.e = executorC1235id;
        this.f = c1426ld;
        this.g = str;
    }

    public final boolean a() {
        ServiceConnectionC0418Qd serviceConnectionC0418Qd;
        boolean bindService;
        try {
            TraceEvent.a("ChildServiceConnectionImpl.bindServiceConnection", null);
            Context context = this.a;
            Intent intent = this.b;
            int i = this.c;
            Handler handler = this.d;
            ExecutorC1235id executorC1235id = this.e;
            String str = this.g;
            if (str != null) {
                serviceConnectionC0418Qd = this;
                bindService = context.bindIsolatedService(intent, i, str, executorC1235id, serviceConnectionC0418Qd);
            } else {
                serviceConnectionC0418Qd = this;
                try {
                    bindService = AbstractC1935tb.a(context, intent, serviceConnectionC0418Qd, i, handler);
                } catch (ReflectiveOperationException e) {
                    try {
                        bindService = context.bindService(intent, serviceConnectionC0418Qd, i);
                    } catch (RuntimeException e2) {
                        throw new RuntimeException(e2.getMessage(), e);
                    }
                }
            }
            serviceConnectionC0418Qd.h = bindService;
            TraceEvent.b("ChildServiceConnectionImpl.bindServiceConnection");
            return serviceConnectionC0418Qd.h;
        } catch (Throwable th) {
            TraceEvent.b("ChildServiceConnectionImpl.bindServiceConnection");
            throw th;
        }
    }

    public final void b() {
        if (this.h) {
            this.a.unbindService(this);
            this.h = false;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        final C1426ld c1426ld = this.f;
        if (c1426ld == null) {
            Log.w("cr_ChildServiceConn", "onServiceConnected after timeout ".concat(String.valueOf(componentName)));
            return;
        }
        C1809rd c1809rd = c1426ld.a;
        if (c1809rd.b.getLooper() == Looper.myLooper()) {
            c1809rd.g(iBinder);
        } else {
            c1809rd.b.post(new Runnable() { // from class: WV.kd
                @Override // java.lang.Runnable
                public final void run() {
                    C1426ld.this.a.g(iBinder);
                }
            });
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C1426ld c1426ld = this.f;
        if (c1426ld != null) {
            C1809rd c1809rd = c1426ld.a;
            if (c1809rd.b.getLooper() == Looper.myLooper()) {
                c1809rd.h();
            } else {
                c1809rd.b.post(new RunnableC1170hd(1, c1426ld));
            }
        }
    }
}
