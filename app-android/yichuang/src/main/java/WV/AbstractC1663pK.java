package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pK, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1663pK {
    public static int a(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static void b(long j, String str) {
        g(str, j, 10L, 180000L, 50);
    }

    public static void c(String str, boolean z) {
        FW.a.b(str, z);
    }

    public static void d(int i, String str) {
        FW.a.f(2, str, i, 1, 1000, 50);
    }

    public static void e(int i, String str) {
        FW.a.f(2, str, i, 1, 100, 50);
    }

    public static void f(int i, String str, int i2, int i3) {
        FW.a.f(2, str, i, 1, i2, i3);
    }

    public static void g(String str, long j, long j2, long j3, int i) {
        FW.a.f(2, str, a(j), a(j2), a(j3), i);
    }

    public static void h(int i, int i2, String str) {
        FW.a.f(3, str, i, 1, i2, i2 + 1);
    }

    public static void i(long j, String str) {
        g(str, j, 1L, 3600000L, 50);
    }

    public static void j(int i, String str) {
        FW.a.e(i, str);
    }

    public static void k(long j, String str) {
        g(str, j, 1L, 10000L, 50);
    }
}
