package org.chromium.components.ip_protection_auth;

import WV.AbstractC0721ah;
import WV.AbstractC1915tH;
import WV.BinderC1893sx;
import WV.C0564Vt;
import WV.C1702px;
import WV.C1766qx;
import WV.InterfaceC0616Xt;
import WV.ServiceConnectionC1829rx;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;
import org.chromium.components.ip_protection_auth.IpProtectionAuthServiceCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class IpProtectionAuthClient implements AutoCloseable {
    public InterfaceC0616Xt a;
    public ServiceConnectionC1829rx b;
    public final C1766qx c = new C1766qx();

    public IpProtectionAuthClient(ServiceConnectionC1829rx serviceConnectionC1829rx, InterfaceC0616Xt interfaceC0616Xt) {
        this.b = serviceConnectionC1829rx;
        this.a = interfaceC0616Xt;
    }

    public static void createConnectedInstance(final IpProtectionAuthServiceCallback ipProtectionAuthServiceCallback) {
        ServiceInfo serviceInfo;
        final Intent intent = new Intent("android.net.http.IpProtectionAuthService");
        final Context context = AbstractC0721ah.a;
        ResolveInfo resolveService = context.getPackageManager().resolveService(intent, 1048576);
        if (resolveService != null && (serviceInfo = resolveService.serviceInfo) != null) {
            intent.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
            ThreadUtils.d(new Runnable() { // from class: WV.nx
                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    IpProtectionAuthServiceCallback ipProtectionAuthServiceCallback2 = ipProtectionAuthServiceCallback;
                    Intent intent2 = intent;
                    TraceEvent i = TraceEvent.i("IpProtectionAuthClient.Create.TryBind", null);
                    try {
                        ServiceConnectionC1829rx serviceConnectionC1829rx = new ServiceConnectionC1829rx(context2, ipProtectionAuthServiceCallback2);
                        try {
                            if (!context2.bindService(intent2, serviceConnectionC1829rx, 1)) {
                                serviceConnectionC1829rx.a();
                                ipProtectionAuthServiceCallback2.b("bindService() failed: returned false");
                                if (i != null) {
                                    i.close();
                                    return;
                                }
                                return;
                            }
                            if (i != null) {
                                i.close();
                            }
                        } catch (SecurityException e) {
                            serviceConnectionC1829rx.a();
                            ipProtectionAuthServiceCallback2.b("Failed to bind service: ".concat(String.valueOf(e)));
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
            });
        } else {
            final String a = AbstractC1915tH.a("Unable to locate the IP Protection authentication provider package (", intent.getAction(), " action). This is expected if the host system is not set up to provide IP Protection services.");
            ThreadUtils.d(new Runnable() { // from class: WV.mx
                @Override // java.lang.Runnable
                public final void run() {
                    IpProtectionAuthServiceCallback ipProtectionAuthServiceCallback2 = IpProtectionAuthServiceCallback.this;
                    String str = a;
                    TraceEvent i = TraceEvent.i("IpProtectionAuthClient.Create.FailResolveInfo", null);
                    try {
                        ipProtectionAuthServiceCallback2.b(str);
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
            });
        }
    }

    public final void authAndSign(byte[] bArr, IpProtectionByteArrayCallback ipProtectionByteArrayCallback) {
        TraceEvent i = TraceEvent.i("IpProtectionAuthClient.Request.AuthAndSign", null);
        try {
            if (this.a != null) {
                C1766qx c1766qx = this.c;
                c1766qx.getClass();
                C1702px c1702px = new C1702px(c1766qx, ipProtectionByteArrayCallback);
                try {
                    ((C0564Vt) this.a).n(bArr, new BinderC1893sx(c1702px, 0));
                } catch (RemoteException | RuntimeException e) {
                    Log.e("cr_IppAuthClient", "error calling authAndSign", e);
                    c1702px.onError(2);
                }
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Already closed");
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

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.a == null) {
            return;
        }
        final ServiceConnectionC1829rx serviceConnectionC1829rx = this.b;
        Objects.requireNonNull(serviceConnectionC1829rx);
        ThreadUtils.e(new Runnable() { // from class: WV.ox
            @Override // java.lang.Runnable
            public final void run() {
                ServiceConnectionC1829rx.this.a();
            }
        });
        this.b = null;
        this.a = null;
        this.c.a();
    }

    public final void getInitialData(byte[] bArr, IpProtectionByteArrayCallback ipProtectionByteArrayCallback) {
        TraceEvent i = TraceEvent.i("IpProtectionAuthClient.Request.GetInitialData", null);
        try {
            if (this.a != null) {
                C1766qx c1766qx = this.c;
                c1766qx.getClass();
                C1702px c1702px = new C1702px(c1766qx, ipProtectionByteArrayCallback);
                try {
                    ((C0564Vt) this.a).t(bArr, new BinderC1893sx(c1702px, 1));
                } catch (RemoteException | RuntimeException e) {
                    Log.e("cr_IppAuthClient", "error calling getInitialData", e);
                    c1702px.onError(2);
                }
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Already closed");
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

    public final void getProxyConfig(byte[] bArr, IpProtectionByteArrayCallback ipProtectionByteArrayCallback) {
        TraceEvent i = TraceEvent.i("IpProtectionAuthClient.Request.GetProxyConfig", null);
        try {
            if (this.a != null) {
                C1766qx c1766qx = this.c;
                c1766qx.getClass();
                C1702px c1702px = new C1702px(c1766qx, ipProtectionByteArrayCallback);
                try {
                    ((C0564Vt) this.a).w(bArr, new BinderC1893sx(c1702px, 2));
                } catch (RemoteException | RuntimeException e) {
                    Log.e("cr_IppAuthClient", "error calling getProxyConfig", e);
                    c1702px.onError(2);
                }
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Already closed");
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
