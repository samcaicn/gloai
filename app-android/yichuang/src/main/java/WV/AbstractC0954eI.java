package WV;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eI, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0954eI {
    private static String a = "WV.m2";
    private static String b = "com.google.common.flogger.backend.google.GooglePlatform";
    private static String c = "com.google.common.flogger.backend.system.DefaultPlatform";
    private static final String[] d = {"WV.m2", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.common.flogger.backend.system.DefaultPlatform"};

    public static HA b(String str) {
        return AbstractC0825cI.a.c(str);
    }

    public static AbstractC0890dI d() {
        return AbstractC0825cI.a.e();
    }

    public static String f() {
        AbstractC0825cI.a.getClass();
        return "platform: Android";
    }

    public static AbstractC0577Wg g() {
        return AbstractC0825cI.a.h();
    }

    public static int i() {
        return ((C2302zK) C2302zK.b.get()).a;
    }

    public static long j() {
        return AbstractC0825cI.a.k();
    }

    public static AbstractC1144hD l() {
        return g().a();
    }

    public static C1799rT m() {
        return g().b();
    }

    public static boolean n(String str, Level level, boolean z) {
        return g().c(str, level, z);
    }

    public abstract HA c(String str);

    public abstract AbstractC0890dI e();

    public abstract AbstractC0577Wg h();

    public long k() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }
}
