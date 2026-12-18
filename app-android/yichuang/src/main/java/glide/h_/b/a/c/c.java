package glide.h_.b.a.c;

import android.content.Context;
import java.io.UnsupportedEncodingException;

/* compiled from: LogLib.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c {
    public static b a = new a();
    public static boolean b;

    /* compiled from: LogLib.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements b {
        @Override // glide.h_.b.a.c.c.b
        public boolean a(Context context) {
            return false;
        }
    }

    /* compiled from: LogLib.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface b {
        boolean a(Context context);
    }

    public static void a(b bVar) {
        if (b) {
            return;
        }
        if (bVar != null) {
            a = bVar;
        }
        b = true;
    }

    public static boolean b(Context context) {
        return a.a(context);
    }

    public static byte[] c(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    return str.getBytes("UTF-8");
                }
            } catch (UnsupportedEncodingException unused) {
                return str.getBytes();
            }
        }
        return null;
    }
}
