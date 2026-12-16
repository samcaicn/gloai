package WV;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ResolvableConnectionException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC0199Hr implements ServiceConnection {
    public final HashMap a = new HashMap();
    public int b = 2;
    public boolean c;
    public IBinder d;
    public final C0173Gr e;
    public ComponentName f;
    public final /* synthetic */ C0251Jr g;

    public ServiceConnectionC0199Hr(C0251Jr c0251Jr, C0173Gr c0173Gr) {
        this.g = c0251Jr;
        this.e = c0173Gr;
    }

    public static ConnectionResult a(ServiceConnectionC0199Hr serviceConnectionC0199Hr, String str, Executor executor) {
        StrictMode.VmPolicy.Builder permitUnsafeIntentLaunch;
        try {
            Context context = serviceConnectionC0199Hr.g.b;
            C0173Gr c0173Gr = serviceConnectionC0199Hr.e;
            Uri uri = AbstractC1858sO.a;
            String str2 = c0173Gr.a;
            Intent intent = null;
            if (str2 != null) {
                if (c0173Gr.b) {
                    intent = AbstractC1858sO.a(context, str2);
                }
                if (intent == null) {
                    intent = new Intent(str2).setPackage("com.google.android.gms");
                }
            } else {
                intent = new Intent().setComponent(null);
            }
            Intent intent2 = intent;
            serviceConnectionC0199Hr.b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                permitUnsafeIntentLaunch = new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch();
                StrictMode.setVmPolicy(permitUnsafeIntentLaunch.build());
            }
            try {
                C0251Jr c0251Jr = serviceConnectionC0199Hr.g;
                boolean a = c0251Jr.d.a(c0251Jr.b, str, intent2, serviceConnectionC0199Hr, executor);
                serviceConnectionC0199Hr.c = a;
                if (a) {
                    serviceConnectionC0199Hr.g.c.sendMessageDelayed(serviceConnectionC0199Hr.g.c.obtainMessage(1, serviceConnectionC0199Hr.e), serviceConnectionC0199Hr.g.f);
                    ConnectionResult connectionResult = ConnectionResult.e;
                    StrictMode.setVmPolicy(vmPolicy);
                    return connectionResult;
                }
                serviceConnectionC0199Hr.b = 2;
                try {
                    C0251Jr c0251Jr2 = serviceConnectionC0199Hr.g;
                    c0251Jr2.d.b(c0251Jr2.b, serviceConnectionC0199Hr);
                } catch (IllegalArgumentException unused) {
                }
                ConnectionResult connectionResult2 = new ConnectionResult(16);
                StrictMode.setVmPolicy(vmPolicy);
                return connectionResult2;
            } catch (Throwable th) {
                StrictMode.setVmPolicy(vmPolicy);
                throw th;
            }
        } catch (ResolvableConnectionException e) {
            return e.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.g.a) {
            try {
                this.g.c.removeMessages(1, this.e);
                this.d = iBinder;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.g.a) {
            try {
                this.g.c.removeMessages(1, this.e);
                this.d = null;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
