package com.bytedance.android.live.core.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: DigHoleScreenUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class n {
    public static boolean a(Context context, boolean z, boolean z2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!aq.f3611a || !aq.f3612b) {
            return a(context2);
        }
        if (!z || z2) {
            return a(context2);
        }
        return true;
    }

    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return b(context2) || new com.bytedance.android.live.core.utils.b_.a(context2).a() || c(context2);
    }

    public static boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class) || Build.VERSION.SDK_INT < 28) {
            return false;
        }
        View decorView = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDecorView();
        try {
            Object invoke = decorView.getClass().getMethod("getRootWindowInsets", new Class[0]).invoke(decorView, new Object[0]);
            Object invoke2 = invoke.getClass().getDeclaredMethod("getDisplayCutout", new Class[0]).invoke(invoke, new Object[0]);
            List list = (List) ZeusTransformUtils.preCheckCast(invoke2.getClass().getMethod("getBoundingRects", new Class[0]).invoke(invoke2, new Object[0]), List.class, "com.byted.broadcast.lite");
            if (list != null) {
                return list.size() > 0;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean c(Context context) {
        try {
            Resources resources = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            int identifier = ZeusTransformUtils.getIdentifier(resources, "config_mainBuiltInDisplayCutout", "string", "android", "com.byted.broadcast.lite");
            String string = identifier > 0 ? resources.getString(identifier) : null;
            if (string != null) {
                return !TextUtils.isEmpty(string);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
