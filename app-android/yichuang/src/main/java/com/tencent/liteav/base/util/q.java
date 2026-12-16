package com.tencent.liteav.base.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class q {
    private static boolean a;
    private static final a<CpuUsageMeasurer> b = new a<>(r.b());

    public static int[] a() {
        if (a) {
            a = false;
            b.a();
            CpuUsageMeasurer.a();
            return new int[]{0, 0};
        }
        b.a();
        return CpuUsageMeasurer.a();
    }

    @SuppressLint({"NewApi"})
    public static n a(Context context) {
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
                LiteavLog.i("SystemUtil", "DeviceScreen:[width:%d][height:%d]", Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
                return new n(displayMetrics.widthPixels, displayMetrics.heightPixels);
            }
        } catch (Exception e) {
            LiteavLog.e("SystemUtil", "get screen resolution failed.", e);
        }
        return new n(0, 0);
    }
}
