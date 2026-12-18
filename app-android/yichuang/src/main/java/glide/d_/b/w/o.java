package glide.d_.b.w;

import androidx.annotation.Nullable;
import com.apm.insight.MonitorCrash;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class o {
    public static MonitorCrash a = null;
    public static boolean b = true;

    /* renamed from: c, reason: collision with root package name */
    public static int f1006c = -1;

    /* renamed from: d, reason: collision with root package name */
    public static int f1007d;

    @Nullable
    public static MonitorCrash a() {
        if (b && a == null) {
            MonitorCrash.Config.SdkBuilder sdk = MonitorCrash.Config.sdk("240740");
            sdk.versionName("1.4.7").versionCode(1040790L);
            MonitorCrash initSDK = MonitorCrash.initSDK(glide.d_.b.n.x(), sdk.keyWords("com.apm.insight").token("f81630b5764841ffbc0320ee2361b090").soList("libapminsighta.so", "libapminsightb.so").versionName("1.4.7").versionCode(1040790L).channel("release").disablePageView().build());
            a = initSDK;
            if (initSDK != null) {
                try {
                    initSDK.config().setDeviceId("240740");
                } catch (Throwable unused) {
                }
            }
        }
        return a;
    }

    public static void b(Throwable th, String str) {
        if (glide.d_.b.n.x() != null && d() && b) {
            a().reportCustomErr(str, "INNER", th);
        }
    }

    public static void c() {
        b = false;
    }

    public static boolean d() {
        if (f1006c == -1) {
            f1006c = 5;
        }
        int i = f1007d;
        if (i >= f1006c) {
            return false;
        }
        f1007d = i + 1;
        return true;
    }
}
