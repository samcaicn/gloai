package o.l0.i;

import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import o.g0;
import o.i0;
import o.q;
import o.r;
import o.y;
import o.z;
import okio.ByteString;

/* compiled from: HttpHeaders.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e {
    static {
        ByteString.encodeUtf8("\"\\");
        ByteString.encodeUtf8("\t ,=");
    }

    public static long a(y yVar) {
        return j(yVar.c("Content-Length"));
    }

    public static long b(i0 i0Var) {
        return a(i0Var.N());
    }

    public static boolean c(i0 i0Var) {
        if (i0Var.V().g().equals("HEAD")) {
            return false;
        }
        int d = i0Var.d();
        return (((d >= 100 && d < 200) || d == 204 || d == 304) && b(i0Var) == -1 && !HttpHeaders.Values.CHUNKED.equalsIgnoreCase(i0Var.L(HttpHeaders.Names.TRANSFER_ENCODING))) ? false : true;
    }

    public static boolean d(y yVar) {
        return k(yVar).contains(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD);
    }

    public static boolean e(i0 i0Var) {
        return d(i0Var.N());
    }

    public static int f(String str, int i2) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i2;
        }
    }

    public static void g(r rVar, z zVar, y yVar) {
        if (rVar == r.a) {
            return;
        }
        List<q> f2 = q.f(zVar, yVar);
        if (f2.isEmpty()) {
            return;
        }
        rVar.a(zVar, f2);
    }

    public static int h(String str, int i2, String str2) {
        while (i2 < str.length() && str2.indexOf(str.charAt(i2)) == -1) {
            i2++;
        }
        return i2;
    }

    public static int i(String str, int i2) {
        char charAt;
        while (i2 < str.length() && ((charAt = str.charAt(i2)) == ' ' || charAt == '\t')) {
            i2++;
        }
        return i2;
    }

    public static long j(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static Set<String> k(y yVar) {
        Set<String> emptySet = Collections.emptySet();
        int h2 = yVar.h();
        for (int i2 = 0; i2 < h2; i2++) {
            if ("Vary".equalsIgnoreCase(yVar.e(i2))) {
                String i3 = yVar.i(i2);
                if (emptySet.isEmpty()) {
                    emptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : i3.split(",")) {
                    emptySet.add(str.trim());
                }
            }
        }
        return emptySet;
    }

    public static Set<String> l(i0 i0Var) {
        return k(i0Var.N());
    }

    public static y m(y yVar, y yVar2) {
        Set<String> k2 = k(yVar2);
        if (k2.isEmpty()) {
            return o.l0.e.c;
        }
        y.a aVar = new y.a();
        int h2 = yVar.h();
        for (int i2 = 0; i2 < h2; i2++) {
            String e = yVar.e(i2);
            if (k2.contains(e)) {
                aVar.a(e, yVar.i(i2));
            }
        }
        return aVar.f();
    }

    public static y n(i0 i0Var) {
        return m(i0Var.Q().V().e(), i0Var.N());
    }

    public static boolean o(i0 i0Var, y yVar, g0 g0Var) {
        for (String str : l(i0Var)) {
            if (!Objects.equals(yVar.j(str), g0Var.d(str))) {
                return false;
            }
        }
        return true;
    }
}
