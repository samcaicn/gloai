package com.bytedance.sdk.component.a.b.a_.c_;

import com.bytedance.sdk.component.a.b.s;
import com.bytedance.sdk.component.a.b.y;
import java.net.Proxy;

/* compiled from: RequestLine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class i {
    public static String a(y yVar, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(yVar.b());
        sb.append(' ');
        if (b(yVar, type)) {
            sb.append(yVar.a());
        } else {
            sb.append(a(yVar.a()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    private static boolean b(y yVar, Proxy.Type type) {
        return !yVar.g() && type == Proxy.Type.HTTP;
    }

    public static String a(s sVar) {
        String i = sVar.i();
        String k = sVar.k();
        if (k == null) {
            return i;
        }
        return i + '?' + k;
    }
}
