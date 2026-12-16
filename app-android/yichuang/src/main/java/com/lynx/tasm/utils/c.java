package com.lynx.tasm.utils;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.TextView;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

/* compiled from: DeviceUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private static boolean a = false;
    private static boolean b = false;
    private static Typeface c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f124d;

    public static synchronized boolean a() {
        boolean z;
        synchronized (c.class) {
            if (!a) {
                try {
                    if (ZeusTransformUtils.forName("miui.os.Build", "com.byted.broadcast.lite") != null) {
                        b = true;
                    }
                } catch (Exception unused) {
                }
                a = true;
            }
            z = b;
        }
        return z;
    }

    public static synchronized Typeface b() {
        synchronized (c.class) {
            if (!a()) {
                return null;
            }
            if (f124d) {
                return c;
            }
            try {
                TextPaint paint = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxEnv.e().v(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPaint();
                if (paint != null) {
                    c = paint.getTypeface();
                }
            } catch (Exception unused) {
                LLog.e("Lynx", "get default typeface failed");
            }
            f124d = true;
            return c;
        }
    }

    public static boolean c() {
        return "HUAWEI".equals(Build.MANUFACTURER);
    }

    public static boolean d() {
        String str = Build.BRAND;
        return str != null && str.toLowerCase(Locale.ENGLISH).indexOf("meizu") > -1;
    }

    public static boolean e() {
        if (!d() || TextUtils.isEmpty(Build.DEVICE)) {
            return false;
        }
        return Build.DEVICE.contains("15");
    }
}
