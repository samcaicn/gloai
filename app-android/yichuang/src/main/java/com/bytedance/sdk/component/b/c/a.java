package com.bytedance.sdk.component.b.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.date.DateDef;
import com.bytedance.geckox.net.Api;
import com.bytedance.sdk.component.b.a;
import com.bytedance.sdk.component.b.d.g;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: AppConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements g.a {
    final com.bytedance.sdk.component.b.d.g a;
    private final boolean b;
    private volatile boolean c;
    private boolean d;
    private boolean e;
    private long f;
    private long g;
    private ThreadPoolExecutor h;
    private AtomicBoolean i;
    private final Context j;
    private volatile boolean k;
    private com.bytedance.sdk.component.b.a l;
    private int m;

    public a(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = false;
        this.d = true;
        this.e = false;
        this.f = 0L;
        this.g = 0L;
        this.h = null;
        this.i = new AtomicBoolean(false);
        this.k = false;
        this.a = new com.bytedance.sdk.component.b.d.g(Looper.getMainLooper(), this);
        this.j = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = com.bytedance.sdk.component.b.d.f.a(context2);
        this.m = i;
    }

    public void a() {
        a(false);
    }

    public synchronized void a(boolean z) {
        if (this.b) {
            d(z);
        } else if (this.f <= 0) {
            try {
                f().execute(new Runnable() { // from class: com.bytedance.sdk.component.b.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.b();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    synchronized void b() {
        if (System.currentTimeMillis() - this.f > DateDef.HOUR) {
            this.f = System.currentTimeMillis();
            try {
                if (g.a().a(this.m).h() != null) {
                    g.a().a(this.m).h().b();
                }
            } catch (Exception unused) {
            }
        }
    }

    private void d(boolean z) {
        if (this.e) {
            return;
        }
        if (this.d) {
            this.d = false;
            this.f = 0L;
            this.g = 0L;
        }
        long j = z ? 10800000L : 43200000L;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f <= j || currentTimeMillis - this.g <= AppConstants.BLOCK_WV_NETWORK_DELAY_MILLIS) {
            return;
        }
        boolean a = com.bytedance.sdk.component.b.d.e.a(this.j);
        if (!this.k || a) {
            b(a);
        }
    }

    public boolean b(final boolean z) {
        com.bytedance.sdk.component.b.d.b.b("TNCManager", "doRefresh: updating state " + this.i.get());
        if (!this.i.compareAndSet(false, true)) {
            com.bytedance.sdk.component.b.d.b.b("TNCManager", "doRefresh, already running");
            return false;
        }
        if (z) {
            this.g = System.currentTimeMillis();
        }
        f().execute(new Runnable() { // from class: com.bytedance.sdk.component.b.c.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.c(z);
            }
        });
        return true;
    }

    @Override // com.bytedance.sdk.component.b.d.g.a
    public void a(Message message) {
        int i = message.what;
        if (i == 101) {
            this.e = false;
            this.f = System.currentTimeMillis();
            com.bytedance.sdk.component.b.d.b.b("TNCManager", "doRefresh, succ");
            if (this.d) {
                a();
            }
            this.i.set(false);
            return;
        }
        if (i != 102) {
            return;
        }
        this.e = false;
        if (this.d) {
            a();
        }
        com.bytedance.sdk.component.b.d.b.b("TNCManager", "doRefresh, error");
        this.i.set(false);
    }

    public synchronized void c() {
        if (this.k) {
            return;
        }
        this.k = true;
        long j = this.j.getSharedPreferences("ss_app_config", 0).getLong("last_refresh_time", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (j > currentTimeMillis) {
            j = currentTimeMillis;
        }
        this.f = j;
        if (g.a().a(this.m).h() != null) {
            g.a().a(this.m).h().a();
        }
    }

    public void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            if (this.b) {
                c();
            } else {
                b();
            }
        } catch (Throwable unused) {
        }
    }

    void c(boolean z) {
        com.bytedance.sdk.component.b.d.b.b("TNCManager", "doRefresh, actual request");
        c();
        this.e = true;
        if (!z) {
            this.a.sendEmptyMessage(102);
            return;
        }
        try {
            g();
        } catch (Exception unused) {
            this.i.set(false);
        }
    }

    public String[] e() {
        String[] f = g.a().a(this.m).d() != null ? g.a().a(this.m).d().f() : null;
        return (f == null || f.length <= 0) ? new String[0] : f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Object obj) throws Exception {
        JSONObject jSONObject;
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            String str = (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            jSONObject = new JSONObject(str);
            if (!"success".equals(jSONObject.getString("message"))) {
                return false;
            }
        } else {
            jSONObject = ZeusTransformUtils.instanceOf(obj, JSONObject.class) ? (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        synchronized (this) {
            SharedPreferences.Editor edit = this.j.getSharedPreferences("ss_app_config", 0).edit();
            edit.putLong("last_refresh_time", System.currentTimeMillis());
            edit.apply();
        }
        if (g.a().a(this.m).h() == null) {
            return true;
        }
        g.a().a(this.m).h().a(jSONObject2);
        return true;
    }

    private boolean g() {
        String[] e = e();
        if (e != null && e.length != 0) {
            a(0);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i) {
        String[] e = e();
        if (e == null || e.length <= i) {
            b(102);
            return;
        }
        String str = e[i];
        if (TextUtils.isEmpty(str)) {
            b(102);
            return;
        }
        try {
            String a = a(str);
            if (TextUtils.isEmpty(a)) {
                b(102);
                return;
            }
            com.bytedance.sdk.component.b.b.a b = h().b();
            b.a(a);
            a(b);
            b.a(new com.bytedance.sdk.component.b.a.a() { // from class: com.bytedance.sdk.component.b.c.a.3
                @Override // com.bytedance.sdk.component.b.a.a
                public void onResponse(com.bytedance.sdk.component.b.b.b bVar, com.bytedance.sdk.component.b.b bVar2) {
                    JSONObject jSONObject;
                    if (bVar2 == null || !bVar2.e()) {
                        a.this.a(i + 1);
                        return;
                    }
                    String str2 = null;
                    try {
                        jSONObject = new JSONObject(bVar2.d());
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    if (jSONObject == null) {
                        a.this.a(i + 1);
                        return;
                    }
                    try {
                        str2 = jSONObject.getString("message");
                    } catch (Exception unused2) {
                    }
                    if (!"success".equals(str2)) {
                        a.this.a(i + 1);
                        return;
                    }
                    try {
                        if (a.this.a(jSONObject)) {
                            a.this.b(101);
                        } else {
                            a.this.a(i + 1);
                        }
                    } catch (Exception unused3) {
                    }
                }

                @Override // com.bytedance.sdk.component.b.a.a
                public void onFailure(com.bytedance.sdk.component.b.b.b bVar, IOException iOException) {
                    a.this.a(i + 1);
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.component.b.d.b.b("AppConfig", "try app config exception: " + th);
        }
    }

    private com.bytedance.sdk.component.b.a h() {
        if (this.l == null) {
            this.l = new a.C0089a().a(10L, TimeUnit.SECONDS).b(10L, TimeUnit.SECONDS).c(10L, TimeUnit.SECONDS).a();
        }
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        com.bytedance.sdk.component.b.d.g gVar = this.a;
        if (gVar != null) {
            gVar.sendEmptyMessage(i);
        }
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Api.SCHEMA_HTTPS + str + "/get_domains/v4/";
    }

    private void a(com.bytedance.sdk.component.b.b.a aVar) {
        String str;
        if (aVar == null) {
            return;
        }
        Address a = g.a().a(this.m).d() != null ? g.a().a(this.m).d().a(this.j) : null;
        if (a != null && a.hasLatitude() && a.hasLongitude()) {
            aVar.a("latitude", a.getLatitude() + "");
            aVar.a("longitude", a.getLongitude() + "");
            String locality = a.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                aVar.a("city", Uri.encode(locality));
            }
        }
        if (this.c) {
            aVar.a("force", "1");
        }
        try {
            if (Build.VERSION.SDK_INT < 21) {
                str = Build.CPU_ABI;
            } else {
                str = Build.SUPPORTED_ABIS[0];
            }
            aVar.a("abi", str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (g.a().a(this.m).d() != null) {
            aVar.a(com.bytedance.applog.server.Api.KEY_AID, g.a().a(this.m).d().a() + "");
            aVar.a("device_platform", g.a().a(this.m).d().c());
            aVar.a(com.bytedance.applog.server.Api.KEY_CHANNEL, g.a().a(this.m).d().b());
            aVar.a(com.bytedance.applog.server.Api.KEY_VERSION_CODE, g.a().a(this.m).d().d() + "");
            aVar.a("custom_info_1", g.a().a(this.m).d().e());
        }
    }

    public ThreadPoolExecutor f() {
        if (this.h == null) {
            synchronized (a.class) {
                if (this.h == null) {
                    PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DefaultThreadFactory("tnc/AppConfig"));
                    this.h = pThreadPoolExecutor;
                    pThreadPoolExecutor.allowCoreThreadTimeOut(true);
                }
            }
        }
        return this.h;
    }
}
