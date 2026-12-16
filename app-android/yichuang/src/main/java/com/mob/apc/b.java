package com.mob.apc;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.mob.apc.a.f;
import com.mob.tools.utils.e;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public static volatile boolean a;
    private static Context b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        HashMap<String, Object> a(int i, String str);

        boolean a(String str);
    }

    /* renamed from: com.mob.apc.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface InterfaceC0138b {
        com.mob.apc.a a(String str, com.mob.apc.a aVar, long j);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(Bundle bundle);
    }

    static {
        f.a().b("APC : 2021.11.07", new Object[0]);
    }

    public static void a(Context context) {
        b = context.getApplicationContext();
    }

    public static Context a() {
        return b;
    }

    public static void a(String str, InterfaceC0138b interfaceC0138b) {
        a = true;
        com.mob.apc.a.c.a().a(str, interfaceC0138b);
    }

    public static com.mob.apc.a a(int i, String str, String str2, com.mob.apc.a aVar, long j) {
        if (Thread.currentThread().getId() != Looper.getMainLooper().getThread().getId()) {
            return com.mob.apc.a.c.a().a(i, str, str2, aVar, j);
        }
        f.a().b("[sendMessage] not allow main thread to invoke", new Object[0]);
        throw new APCException("not allow main thread to invoke");
    }

    public static void a(e<List<String>> eVar) {
        com.mob.apc.a.c.a().a(eVar);
    }

    public static void a(c cVar) {
        com.mob.apc.a.c.a().a(cVar);
    }

    public static void a(a aVar) {
        com.mob.apc.a.c.a().a(aVar);
    }
}
