package com.android.ttcjpaysdk.base.statusbar;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayImmersedStatusBarUtils {
    public static final int DEFAULT_STATUS_BAR_ALPHA = 0;
    private static final String KEY_MIUI_INTERNAL_STORAGE = "ro.miui.internal.storage";
    private static final String KEY_MIUI_VERSION_CODE = "ro.miui.ui.version.code";
    private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";
    private static final String KEY_OPPO_VERSION_NAME = "ro.vivo.os.version";
    public static final int STATUS_BAR_ALPHA_20 = 51;

    public static int calculateStatusColor(int i, int i2) {
        float f = 1.0f - (i2 / 255.0f);
        return ((int) (((i & 255) * f) + 0.5d)) | (((int) ((((i >> 16) & 255) * f) + 0.5d)) << 16) | ViewCompat.MEASURED_STATE_MASK | (((int) ((((i >> 8) & 255) * f) + 0.5d)) << 8);
    }

    private static void enableTransparentStatusBar(Activity activity) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | getNormalSystemUiFlags());
    }

    private static int getNormalSystemUiFlags() {
        if (canUseTransparentStateBar()) {
            return 1280;
        }
        return Build.VERSION.SDK_INT >= 16 ? 256 : 0;
    }

    public static void adjustMaterialTheme(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        if (canUseTransparentStateBar()) {
            enableTransparentStatusBar(activity2);
        } else if (Build.VERSION.SDK_INT >= 16) {
            CJPaySystemUiUtils.appendSystemUiFlags(activity2, 256);
        }
    }

    public static boolean canUseTransparentStateBar() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public static void setStatusBarLightMode(Activity activity, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT < 23 || activity2 == null || ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getDecorView() == null) {
            return;
        }
        if (z) {
            CJPaySystemUiUtils.appendSystemUiFlags(activity2, 9216);
        } else {
            CJPaySystemUiUtils.clearSystemUiFlags(activity2, 8192);
        }
        setMiuiStatusBarLightMode(activity2, z);
        setFlymeStatusBarLightMode(activity2, z);
    }

    public static void adjustStatusBarLightMode(Activity activity, View view) {
        adjustStatusBarLightMode((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), view, true);
    }

    public static void adjustStatusBarLightMode(Activity activity, View view, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (view == null || activity2 == null) {
            return;
        }
        if (canUseTransparentStateBar()) {
            view.setPadding(0, getStatusBarHeight(activity2), 0, 0);
        } else {
            view.setPadding(0, 0, 0, 0);
        }
        setStatusBarLightModeCompatLollipop(activity2, z);
    }

    public static void setStatusBarLightModeCompatLollipop(Activity activity, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        int calculateStatusColor = Build.VERSION.SDK_INT < 23 ? calculateStatusColor(z ? -1 : ViewCompat.MEASURED_STATE_MASK, 51) : 0;
        setStatusBarLightMode(activity2, z);
        setStatusBarColor(activity2, calculateStatusColor);
    }

    private static boolean setFlymeStatusBarLightMode(Activity activity, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 != null && isFlyme()) {
            try {
                WindowManager.LayoutParams attributes = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i = declaredField.getInt(null);
                int i2 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z ? i2 | i : (~i) & i2);
                ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setAttributes(attributes);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private static boolean setMiuiStatusBarLightMode(Activity activity, boolean z) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        try {
            Window window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite");
            if (window != null && isMIUI()) {
                Class<?> cls = window.getClass();
                Class forName = ZeusTransformUtils.forName("android.view.MiuiWindowManager$LayoutParams", "com.byted.broadcast.lite");
                int i = forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(forName);
                Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
                Window window2 = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite");
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(z ? i : 0);
                objArr[1] = Integer.valueOf(i);
                method.invoke(window2, objArr);
                try {
                    if (Build.VERSION.SDK_INT >= 23) {
                        if (z) {
                            CJPaySystemUiUtils.appendSystemUiFlags(activity2, 9216);
                        } else {
                            CJPaySystemUiUtils.clearSystemUiFlags(activity2, 8192);
                        }
                    }
                    return true;
                } catch (Throwable unused) {
                    return true;
                }
            }
        } catch (Throwable unused2) {
        }
        return false;
    }

    public static void setStatusBarColor(Activity activity, int i) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || Build.VERSION.SDK_INT < 21 || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null || window.getStatusBarColor() == i) {
            return;
        }
        window.setStatusBarColor(i);
    }

    public static int getStatusBarHeight(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return 0;
        }
        try {
            Class forName = ZeusTransformUtils.forName("com.android.internal.R$dimen", "com.byted.broadcast.lite");
            return ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDimensionPixelSize(Integer.parseInt(forName.getField("status_bar_height").get(forName.newInstance()).toString()));
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static boolean isMIUI() {
        return (System.getProperty(KEY_MIUI_VERSION_CODE, null) == null && System.getProperty(KEY_MIUI_VERSION_NAME, null) == null && System.getProperty(KEY_MIUI_INTERNAL_STORAGE, null) == null) ? false : true;
    }

    public static boolean isFlyme() {
        try {
            return Build.class.getMethod("hasSmartBar", new Class[0]) != null;
        } catch (Exception unused) {
            return false;
        }
    }
}
