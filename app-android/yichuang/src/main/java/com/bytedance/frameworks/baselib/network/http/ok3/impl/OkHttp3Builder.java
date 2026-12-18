package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import android.os.Build;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ac;
import glide.ae;
import glide.af;
import glide.i_;
import glide.j_;
import glide.k_;
import glide.m_;
import glide.u_;
import glide.x_;
import glide.y_;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OkHttp3Builder {
    private static final int FRAMED_APPLYED = 4;
    private static final int FRAMED_NO_ALL = 3;
    private static final int FRAMED_NO_H2 = 2;
    private static final int FRAMED_NO_SPDY = 1;
    public static final String TAG = "OkHttp3Builder";
    private static int sDisableFramedTransport;
    private static IOkHttpClientBuilderHook sOkHttpClientBuilderHook;
    private Ok3TncBridge mOk3TncBridge;
    private x mOkClient;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IOkHttpClientBuilderHook {
        void addBuilderConfig(x.a aVar);
    }

    private static x checkDisableFramedTransport(x xVar) {
        int i = sDisableFramedTransport;
        if (i <= 0 || i >= 4 || xVar == null) {
            return xVar;
        }
        x.a z = xVar.z();
        setProtocols(z);
        return z.a();
    }

    public static void disableFramedTransport(int i) {
        if (i <= 0 || sDisableFramedTransport != 0) {
            return;
        }
        sDisableFramedTransport = i;
    }

    private static x.a enableTls12OnPreLollipop(x.a aVar) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 16 && i < 22) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
                sSLContext.init(null, null, null);
                aVar.a(new Tls12SocketFactory(sSLContext.getSocketFactory()));
                k a = new k.a(k.a).a(new af[]{af.b}).a();
                ArrayList arrayList = new ArrayList();
                arrayList.add(a);
                arrayList.add(k.b);
                arrayList.add(k.c);
                aVar.b(arrayList);
            } catch (Exception e) {
                Log.e("OkHttpTLSCompat", "Error while setting TLS 1.2", e);
            }
        }
        return aVar;
    }

    public static void setOkHttpClientBuilderHook(IOkHttpClientBuilderHook iOkHttpClientBuilderHook) {
        sOkHttpClientBuilderHook = (IOkHttpClientBuilderHook) ZeusTransformUtils.wrapperContextForParams(iOkHttpClientBuilderHook, IOkHttpClientBuilderHook.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private static void setProtocols(x.a aVar) {
        y yVar;
        if (aVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = sDisableFramedTransport;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    arrayList.add(y.d);
                }
                sDisableFramedTransport = 4;
                arrayList.add(y.b);
                aVar.a(Collections.unmodifiableList(arrayList));
            }
            yVar = y.c;
        } else {
            yVar = y.d;
        }
        arrayList.add(yVar);
        sDisableFramedTransport = 4;
        arrayList.add(y.b);
        aVar.a(Collections.unmodifiableList(arrayList));
    }

    public x build() {
        return build(true);
    }

    public x build(boolean z) {
        if (z) {
            NetworkParams.tryNecessaryInit();
        }
        synchronized (NetworkParams.class) {
            x xVar = this.mOkClient;
            if (xVar != null) {
                checkDisableFramedTransport(xVar);
                return this.mOkClient;
            }
            x.a aVar = new x.a();
            int i = sDisableFramedTransport;
            if (i > 0 && i < 4) {
                setProtocols(aVar);
            }
            aVar.a(new j(15, 180000L, TimeUnit.MILLISECONDS));
            aVar.a(15000L, TimeUnit.MILLISECONDS);
            aVar.b(15000L, TimeUnit.MILLISECONDS);
            aVar.c(15000L, TimeUnit.MILLISECONDS);
            aVar.b(new u() { // from class: com.bytedance.frameworks.baselib.network.http.ok3.impl.OkHttp3Builder.1
                public ac intercept(u.a aVar2) throws IOException {
                    u.a aVar3 = (u.a) ZeusTransformUtils.wrapperContextForParams(aVar2, u.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    aa a = aVar3.a();
                    try {
                        i b = aVar3.b();
                        ae a2 = b != null ? b.a() : null;
                        r1 = a2 != null ? a2.c() : null;
                        if (Logger.debug()) {
                            Logger.d(OkHttp3Builder.TAG, "-call- get res -  req: " + a.hashCode() + " conn: " + b + " route: " + a2 + " addr: " + r1);
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        ac a3 = aVar3.a(a);
                        if (r1 == null) {
                            return a3;
                        }
                        try {
                            ac.a i2 = a3.i();
                            i2.a("x-net-info.remoteaddr", r1.getAddress().getHostAddress());
                            return i2.a();
                        } catch (Throwable unused2) {
                            return a3;
                        }
                    } catch (IOException e) {
                        if (r1 != null) {
                            try {
                                String message = e.getMessage();
                                StringBuilder sb = new StringBuilder();
                                sb.append(r1.getAddress().getHostAddress());
                                sb.append("|");
                                if (message == null) {
                                    message = "null";
                                }
                                sb.append(message);
                                Reflect.on(e).set("detailMessage", sb.toString());
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                        throw e;
                    }
                }
            });
            aVar.a(OkHttp3DnsParserInterceptor.inst());
            aVar.a(m.a);
            aVar.a(new OkHttp3CookieInterceptor());
            aVar.a(new OkHttp3SecurityFactorInterceptor());
            x.a enableTls12OnPreLollipop = enableTls12OnPreLollipop(aVar);
            enableTls12OnPreLollipop.a(true);
            IOkHttpClientBuilderHook iOkHttpClientBuilderHook = sOkHttpClientBuilderHook;
            if (iOkHttpClientBuilderHook != null) {
                iOkHttpClientBuilderHook.addBuilderConfig(enableTls12OnPreLollipop);
            }
            x a = enableTls12OnPreLollipop.a();
            this.mOkClient = a;
            return a;
        }
    }

    public void setOk3TncBridge(Ok3TncBridge ok3TncBridge) {
        this.mOk3TncBridge = (Ok3TncBridge) ZeusTransformUtils.wrapperContextForParams(ok3TncBridge, Ok3TncBridge.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
