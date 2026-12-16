package com.bytedance.sdk.component.log.impl.core;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.a.e;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DBEventUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static long a(int i, Context context) {
        long b = b(i, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        com.bytedance.sdk.component.log.impl.b.c.a("ad limit by memory:" + b);
        return b;
    }

    private static long b(int i, Context context) {
        if (((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return i;
        }
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.freeMemory() / 1048576;
        long j = runtime.totalMemory() / 1048576;
        long maxMemory = runtime.maxMemory() / 1048576;
        long j2 = maxMemory - j;
        com.bytedance.sdk.component.log.impl.b.c.a("ad limit:" + j2 + " free:" + freeMemory + " at:" + i + " tot:" + j + " max:" + maxMemory);
        if (j2 <= 0) {
            if (freeMemory <= 2) {
                return 1L;
            }
            if (freeMemory <= 10) {
                return Math.min(i, 10);
            }
            return Math.min((freeMemory / 2) * 10, i);
        }
        long j3 = (freeMemory + j2) - 10;
        long j4 = j3 / 2;
        com.bytedance.sdk.component.log.impl.b.c.a("ad limit ava:" + j3 + " event:" + j4 + " at:" + i);
        if (j4 <= 2) {
            return 1L;
        }
        if (j4 <= 10) {
            return Math.min(i, 10);
        }
        return Math.min(j4 * 10, i);
    }

    public static boolean a() {
        e b = i.d().b();
        return (b == null || TextUtils.isEmpty(b.a())) ? false : true;
    }

    public static boolean b() {
        e b = i.d().b();
        return (b == null || TextUtils.isEmpty(b.b())) ? false : true;
    }

    public static boolean c() {
        e b = i.d().b();
        return (b == null || TextUtils.isEmpty(b.d())) ? false : true;
    }

    public static boolean d() {
        e b = i.d().b();
        return (b == null || TextUtils.isEmpty(b.e())) ? false : true;
    }

    public static boolean e() {
        e b = i.d().b();
        return (b == null || TextUtils.isEmpty(b.c())) ? false : true;
    }

    public static boolean f() {
        e b = i.d().b();
        return (b == null || TextUtils.isEmpty(b.f())) ? false : true;
    }
}
