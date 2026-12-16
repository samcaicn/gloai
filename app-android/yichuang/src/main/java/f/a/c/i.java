package f.a.c;

import f.aa;
import f.t;
import java.net.Proxy;

/* compiled from: RequestLine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class i {
    public static String a(aa aaVar, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(aaVar.b());
        sb.append(' ');
        if (b(aaVar, type)) {
            sb.append(aaVar.a());
        } else {
            sb.append(a(aaVar.a()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    private static boolean b(aa aaVar, Proxy.Type type) {
        return !aaVar.h() && type == Proxy.Type.HTTP;
    }

    public static String a(t tVar) {
        String h = tVar.h();
        String j = tVar.j();
        if (j == null) {
            return h;
        }
        return h + '?' + j;
    }
}
