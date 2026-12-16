package android.ss.com.vboost.e;

import android.os.Build;
import android.ss.com.vboost.g;
import android.ss.com.vboost.j;
import android.ss.com.vboost.k;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RomUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {
    public static String a(String str) {
        try {
            Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", "com.byted.broadcast.lite");
            return (String) ZeusTransformUtils.preCheckCast(forName.getMethod("get", String.class).invoke(forName, str), String.class, "com.byted.broadcast.lite");
        } catch (Exception unused) {
            c.d("RomUtils", "Failed to read system property " + str);
            return null;
        }
    }

    /* compiled from: RomUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        UNKNOWN(EnvironmentCompat.MEDIA_UNKNOWN, 0),
        SS("ss", 1),
        CHRY("chry", 2),
        XM("xm", 3),
        OP("op", 4),
        VO("vo", 5),
        MZ("mz", 6);

        private String h;
        private int i;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(String str, int i) {
            this.h = str;
            this.i = i;
        }
    }

    public static a a() {
        return b() ? a.SS : c() ? a.CHRY : d() ? a.XM : e() ? a.OP : f() ? a.VO : a.UNKNOWN;
    }

    public static boolean b() {
        String str = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str) && str.contains("samsung");
    }

    public static boolean c() {
        return android.ss.com.vboost.a.a();
    }

    public static boolean d() {
        return k.a();
    }

    public static boolean e() {
        return g.a();
    }

    public static boolean f() {
        return j.a();
    }
}
