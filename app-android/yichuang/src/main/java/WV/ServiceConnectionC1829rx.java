package WV;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import org.chromium.base.TraceEvent;
import org.chromium.components.ip_protection_auth.IpProtectionAuthClient;
import org.chromium.components.ip_protection_auth.IpProtectionAuthServiceCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ServiceConnectionC1829rx implements ServiceConnection {
    public final Context a;
    public IpProtectionAuthServiceCallback b;
    public IpProtectionAuthClient c = null;
    public boolean d = true;

    public ServiceConnectionC1829rx(Context context, IpProtectionAuthServiceCallback ipProtectionAuthServiceCallback) {
        this.a = context;
        this.b = ipProtectionAuthServiceCallback;
    }

    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.unbindService(this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        TraceEvent i = TraceEvent.i("IpProtectionAuthClient.Create.OnBindingDied", null);
        try {
            a();
            IpProtectionAuthClient ipProtectionAuthClient = this.c;
            if (ipProtectionAuthClient != null) {
                ipProtectionAuthClient.c.a();
            }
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

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        TraceEvent i = TraceEvent.i("IpProtectionAuthClient.Create.OnNullBinding", null);
        try {
            a();
            IpProtectionAuthServiceCallback ipProtectionAuthServiceCallback = this.b;
            if (ipProtectionAuthServiceCallback == null) {
                if (i != null) {
                    i.close();
                }
            } else {
                ipProtectionAuthServiceCallback.b("Service returned null from onBind()");
                this.b = null;
                if (i != null) {
                    i.close();
                }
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

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, WV.Vt] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC0616Xt interfaceC0616Xt;
        TraceEvent i = TraceEvent.i("IpProtectionAuthClient.Create.OnServiceConnected", null);
        try {
            if (this.b == null) {
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            int i2 = AbstractBinderC0590Wt.a;
            if (iBinder == null) {
                interfaceC0616Xt = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("org.chromium.components.ip_protection_auth.common.IIpProtectionAuthService");
                if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0616Xt)) {
                    interfaceC0616Xt = (InterfaceC0616Xt) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = iBinder;
                    interfaceC0616Xt = obj;
                }
            }
            IpProtectionAuthClient ipProtectionAuthClient = new IpProtectionAuthClient(this, interfaceC0616Xt);
            this.c = ipProtectionAuthClient;
            this.b.a(ipProtectionAuthClient);
            this.b = null;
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

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        TraceEvent i = TraceEvent.i("IpProtectionAuthClient.Create.OnServiceDisconnected", null);
        try {
            a();
            IpProtectionAuthClient ipProtectionAuthClient = this.c;
            if (ipProtectionAuthClient != null) {
                ipProtectionAuthClient.c.a();
            }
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
}
