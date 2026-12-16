package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.MonitorCrash;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private static MonitorCrash f856a = null;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f857b = true;

    /* renamed from: c, reason: collision with root package name */
    private static int f858c = -1;
    private static int d;

    public static MonitorCrash a() {
        if (f857b && f856a == null) {
            MonitorCrash.Config.SdkBuilder sdk = MonitorCrash.Config.sdk("240740");
            sdk.versionName("1.4.7").versionCode(1040790L);
            MonitorCrash initSDK = MonitorCrash.initSDK((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), sdk.keyWords("com.apm.insight").token("f81630b5764841ffbc0320ee2361b090").soList("libapminsighta.so", "libapminsightb.so").versionName("1.4.7").versionCode(1040790L).channel("release").disablePageView().build());
            f856a = initSDK;
            if (initSDK != null) {
                try {
                    initSDK.config().setDeviceId("240740");
                } catch (Throwable unused) {
                }
            }
        }
        return f856a;
    }

    public static void a(Throwable th, String str) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && c() && f857b) {
            a().reportCustomErr(str, "INNER", th);
        }
    }

    public static void b() {
        f857b = false;
    }

    private static boolean c() {
        if (f858c == -1) {
            f858c = 5;
        }
        int i = d;
        if (i >= f858c) {
            return false;
        }
        d = i + 1;
        return true;
    }
}
