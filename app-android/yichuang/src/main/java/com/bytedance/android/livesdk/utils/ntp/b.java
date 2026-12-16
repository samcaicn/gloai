package com.bytedance.android.livesdk.utils.ntp;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NtpTrustedTime.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static b a;
    private static Context b;
    private final String c;
    private final long d;
    private ConnectivityManager e;
    private boolean f;
    private long g;
    private long h;
    private long i;

    private b(String str, long j) {
        this.c = str;
        this.d = j;
    }

    public static synchronized b a(Context context, String str, long j) {
        b bVar;
        synchronized (b.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (a == null) {
                a = new b(str, j);
                b = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            bVar = a;
        }
        return bVar;
    }

    public boolean a() {
        if (TextUtils.isEmpty(this.c)) {
            return false;
        }
        synchronized (this) {
            if (this.e == null) {
                this.e = (ConnectivityManager) ZeusTransformUtils.preCheckCast(b.getSystemService("connectivity"), ConnectivityManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        ConnectivityManager connectivityManager = this.e;
        NetworkInfo activeNetworkInfo = connectivityManager == null ? null : NetWorkUtilsHook.getActiveNetworkInfo(connectivityManager, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return false;
        }
        c cVar = new c();
        if (!cVar.a(this.c, (int) this.d)) {
            return false;
        }
        this.f = true;
        this.g = cVar.a();
        this.h = cVar.b();
        this.i = cVar.c() / 2;
        return true;
    }

    public boolean b() {
        return this.f;
    }

    public long c() {
        if (this.f) {
            return SystemClock.elapsedRealtime() - this.h;
        }
        return Long.MAX_VALUE;
    }

    public long d() {
        if (!this.f) {
            return br.a();
        }
        return this.g + c();
    }
}
