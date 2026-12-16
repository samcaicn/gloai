package com.monitor.cloudmessage.h;

import android.util.Log;

/* compiled from: Logger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class d {
    public static boolean a = false;
    private static c b;
    private static c c;

    public static boolean a() {
        return a;
    }

    static {
        c cVar = new c() { // from class: com.monitor.cloudmessage.h.d.1
            @Override // com.monitor.cloudmessage.h.c
            public final void a(String str, String... strArr) {
                Log.i(str, d.a(strArr));
            }

            @Override // com.monitor.cloudmessage.h.c
            public final void b(String str, String... strArr) {
                Log.d(str, d.a(strArr));
            }

            @Override // com.monitor.cloudmessage.h.c
            public final void a(String str, Throwable th, String... strArr) {
                String a2 = d.a(strArr);
                if (a2 == null) {
                    a2 = "";
                }
                Log.e(str, a2 + "  " + Log.getStackTraceString(th));
            }
        };
        b = cVar;
        c = cVar;
    }

    public static void a(String str, String... strArr) {
        c cVar = c;
        if (cVar != null) {
            cVar.a(str, strArr);
        }
    }

    public static void b(String str, String... strArr) {
        c cVar = c;
        if (cVar != null) {
            cVar.b(str, strArr);
        }
    }

    public static void a(String str, Throwable th, String... strArr) {
        c cVar = c;
        if (cVar != null) {
            cVar.a(str, th, strArr);
        }
    }

    static /* synthetic */ String a(String[] strArr) {
        StringBuilder sb = new StringBuilder(400);
        for (String str : strArr) {
            sb.append(str);
        }
        return sb.toString();
    }
}
