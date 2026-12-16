package com.bytedance.sdk.component.a.b.a.c;

import com.bytedance.sdk.open.aweme.core.net.OpenNetMethod;

/* compiled from: HttpMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class f {
    public static boolean a(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    public static boolean b(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals(OpenNetMethod.PROPPATCH) || str.equals(OpenNetMethod.REPORT);
    }

    public static boolean c(String str) {
        return b(str) || str.equals("OPTIONS") || str.equals("DELETE") || str.equals(OpenNetMethod.PROPFIND) || str.equals(OpenNetMethod.MKCOL) || str.equals(OpenNetMethod.LOCK);
    }

    public static boolean d(String str) {
        return str.equals(OpenNetMethod.PROPFIND);
    }

    public static boolean e(String str) {
        return !str.equals(OpenNetMethod.PROPFIND);
    }
}
