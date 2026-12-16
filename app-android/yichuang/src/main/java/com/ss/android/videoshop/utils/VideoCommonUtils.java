package com.ss.android.videoshop.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.PowerManager;
import android.view.View;
import com.ss.android.videoshop.entity.PlayEntity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.Reference;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoCommonUtils {
    private static final float EPS = 1.0E-5f;

    public static float constrainValue(float f2, float f3, float f4) {
        return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
    }

    public static boolean isBigger(float f2, float f3) {
        return f2 - f3 > EPS;
    }

    public static boolean isLess(float f2, float f3) {
        return f3 - f2 > EPS;
    }

    public static int timeToPercent(long j, long j2) {
        if (j2 > 0) {
            return (int) (((j * 1.0d) / j2) * 100.0d);
        }
        return 0;
    }

    public static boolean isEqual(float f2, float f3) {
        return isEqual(f2, f3, EPS);
    }

    public static boolean isEqual(float f2, float f3, float f4) {
        return Math.abs(f2 - f3) < f4;
    }

    public static boolean isScreenInteractive(Context context) {
        try {
            PowerManager powerManager = (PowerManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("power"), PowerManager.class, "com.byted.broadcast.lite");
            if (Build.VERSION.SDK_INT < 20 || !powerManager.isInteractive()) {
                if (!powerManager.isScreenOn()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static <T> T unwrapRef(Reference<T> reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T safeCast(Object obj, Class<T> cls) {
        if (cls == null || obj == 0 || !ZeusTransformUtils.instanceOf(cls, obj)) {
            return null;
        }
        return obj;
    }

    public static Activity safeCastActivity(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(Activity.class, context2)) {
            return (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite");
        }
        if (ZeusTransformUtils.instanceOf(ContextWrapper.class, context2)) {
            return (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(safeCastActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public static Activity getViewAttachedActivity(View view) {
        if (view == null) {
            return null;
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(safeCastActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null) {
            return activity;
        }
        View rootView = view.getRootView();
        if (rootView == null) {
            return null;
        }
        View findViewById = rootView.findViewById(R.id.content);
        if (findViewById != null) {
            activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(safeCastActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(findViewById.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        }
        return activity != null ? activity : (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(safeCastActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(rootView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
    }

    public static void setBusinessInfo(PlayEntity playEntity, String str, Object obj) {
        if (playEntity != null) {
            try {
                Map map = (Map) ZeusTransformUtils.preCheckCast(playEntity.getBusinessModel(Map.class), Map.class, "com.byted.broadcast.lite");
                if (map != null) {
                    map.put(str, obj);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static Object getBusinessInfo(PlayEntity playEntity, String str) {
        if (playEntity == null) {
            return null;
        }
        try {
            Map map = (Map) ZeusTransformUtils.preCheckCast(playEntity.getBusinessModel(Map.class), Map.class, "com.byted.broadcast.lite");
            if (map != null) {
                return map.get(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
