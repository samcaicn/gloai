package cn.sharesdk.framework.utils;

import android.content.Context;
import com.mob.tools.utils.ResHelper;

/* compiled from: SizeHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j {
    public static float a = 1.5f;
    public static int b = 540;

    /* renamed from: c, reason: collision with root package name */
    private static Context f157c;

    public static void a(Context context) {
        Context context2 = f157c;
        if (context2 == null || context2 != context.getApplicationContext()) {
            f157c = context;
        }
    }

    public static int b(int i) {
        return ResHelper.designToDevice(f157c, b, i);
    }

    public static int a(int i) {
        return ResHelper.designToDevice(f157c, a, i);
    }
}
