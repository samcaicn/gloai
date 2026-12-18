package com.umeng.ccg;

import java.util.HashMap;
import java.util.Map;

/* compiled from: CcgSwitch.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class b {
    private static volatile boolean a = true;
    private static volatile boolean b = true;
    private static volatile boolean c = true;
    private static volatile boolean d = true;
    private static Object e;
    private static Map<String, Boolean> f;

    static {
        if (0 == 0) {
            f = new HashMap();
            e = new Object();
        }
    }

    public static boolean a() {
        boolean z;
        synchronized (e) {
            z = a;
        }
        return z;
    }

    public static boolean b() {
        boolean z;
        synchronized (e) {
            z = b;
        }
        return z;
    }

    public static boolean c() {
        boolean z;
        synchronized (e) {
            z = c;
        }
        return z;
    }

    public static boolean d() {
        boolean z;
        synchronized (e) {
            z = d;
        }
        return z;
    }

    public static void a(boolean z) {
        synchronized (e) {
            d = z;
            glide.put(a.e, Boolean.valueOf(z));
        }
    }

    public static boolean a(String str) {
        boolean booleanValue;
        synchronized (e) {
            booleanValue = glide.containsKey(str) ? glide.get(str).booleanValue() : true;
        }
        return booleanValue;
    }
}
