package f.a0.a.s;

import f.a0.a.z.n;
import java.io.PrintWriter;
import java.io.StringWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b {
    public static String a(Object obj) {
        return obj == null ? "" : obj.toString();
    }

    public static String b(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static int c(Object obj) {
        if (obj == null) {
            return -1;
        }
        return n.a(obj.toString());
    }
}
