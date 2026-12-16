package com.bytedance.android.livesdk.open.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ImmersedStatusBarUtils {
    public static final int STATUS_BAR_ALPHA_20 = 51;
    private static Field sMeizuDarkFlag;
    private static Field sMeizuFlags;
    private static Field sMiuiDarkMode;
    private static Method sSetExtraFlags;

    public static int calculateStatusColor(int i, int i2) {
        float f = 1.0f - (i2 / 255.0f);
        int i3 = (i >> 16) & NormalGiftView.ALPHA_255;
        return ((int) (((i & NormalGiftView.ALPHA_255) * f) + 0.5d)) | (((int) ((i3 * f) + 0.5d)) << 16) | (-16777216) | (((int) ((((i >> 8) & NormalGiftView.ALPHA_255) * f) + 0.5d)) << 8);
    }

    public static void disableImmersiveMode(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        disableImmersiveMode(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
    }

    public static void disableImmersiveMode(Window window) {
        if (window != null && Build.VERSION.SDK_INT >= 21) {
            window.clearFlags(Integer.MIN_VALUE);
        }
    }

    public static void enableImmersiveMode(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        enableImmersiveMode(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
    }

    public static void enableImmersiveMode(Window window) {
        if (window != null && Build.VERSION.SDK_INT >= 21) {
            window.addFlags(Integer.MIN_VALUE);
        }
    }

    public static void enableTranslucentMode(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        enableTranslucentMode(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
    }

    public static void enableTranslucentMode(Window window) {
        if (window != null && Build.VERSION.SDK_INT >= 21) {
            window.addFlags(67108864);
        }
    }

    private static void enableTransparentStatusBar(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        enableTransparentStatusBar(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
    }

    public static void enableTransparentStatusBar(Window window) {
        if (window == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | getNormalSystemUiFlags());
    }

    public static void adjustEnterFullScreen(Activity activity) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null) {
            return;
        }
        enterFullScreenForJellyBean(window, window.getDecorView(), 0);
    }

    private static void enterFullScreenForJellyBean(Window window, View view, int i) {
        if (window == null || view == null || Build.VERSION.SDK_INT < 16) {
            return;
        }
        if (hasWindowFullscreenFlag(window)) {
            window.clearFlags(1024);
        }
        int systemUiVisibility = view.getSystemUiVisibility();
        int i2 = Build.VERSION.SDK_INT >= 19 ? 5124 : 1028;
        if (i != 0) {
            i2 |= i;
        }
        if (systemUiVisibility != i2) {
            view.setSystemUiVisibility(i2);
        }
    }

    private static void exitFullScreenForJellyBean(Window window, View view, boolean z) {
        if (window == null || view == null || Build.VERSION.SDK_INT < 16) {
            return;
        }
        if (hasWindowFullscreenFlag(window)) {
            window.clearFlags(1024);
        }
        int systemUiVisibility = view.getSystemUiVisibility();
        int normalSystemUiFlags = getNormalSystemUiFlags();
        if (systemUiVisibility != normalSystemUiFlags) {
            view.setSystemUiVisibility(normalSystemUiFlags);
        }
    }

    private static int getNormalSystemUiFlags() {
        if (canUseTransparentStateBar()) {
            return 1280;
        }
        return Build.VERSION.SDK_INT >= 16 ? 256 : 0;
    }

    public static void enterFullScreen(Activity activity) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 16) {
            if (hasWindowFullscreenFlag(window)) {
                return;
            }
            window.addFlags(1024);
            return;
        }
        enterFullScreenForJellyBean(window, window.getDecorView(), 0);
    }

    public static void enterFullScreen(Dialog dialog) {
        Window window;
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 16) {
            if (hasWindowFullscreenFlag(window)) {
                return;
            }
            window.addFlags(1024);
            return;
        }
        enterFullScreenForJellyBean(window, window.getDecorView(), 0);
    }

    public static void enterFullScreenHideNavigation(Activity activity) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 16) {
            if (hasWindowFullscreenFlag(window)) {
                return;
            }
            window.addFlags(1024);
        } else if (i < 19) {
            enterFullScreenForJellyBean(window, window.getDecorView(), 0);
        } else {
            enterFullScreenForJellyBean(window, window.getDecorView(), 514);
        }
    }

    public static void exitFullScreen(Activity activity) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 16) {
            if (hasWindowFullscreenFlag(window)) {
                window.clearFlags(1024);
                return;
            }
            return;
        }
        exitFullScreenForJellyBean(window, window.getDecorView(), false);
    }

    public static boolean hasWindowFullscreenFlag(Window window) {
        return (window == null || window.getAttributes() == null || (window.getAttributes().flags & 1024) != 1024) ? false : true;
    }

    public static void adjustMaterialTheme(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        if (canUseTransparentStateBar()) {
            enableTransparentStatusBar(activity2);
        } else if (Build.VERSION.SDK_INT >= 16) {
            SystemUiUtils.appendSystemUiFlags(activity2, 256);
        }
    }

    public static void disableLayoutFullscreen(Activity activity) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null || !isLayoutFullscreen(activity2)) {
            return;
        }
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(BitOperationUtils.clearFlag(decorView.getSystemUiVisibility(), 1024));
    }

    public static boolean canUseTransparentStateBar() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public static boolean isLayoutFullscreen(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        return activity2 != null && Build.VERSION.SDK_INT >= 16 && BitOperationUtils.hasFlag(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getDecorView().getSystemUiVisibility(), 1024);
    }

    public static void setStatusBarLightMode(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        setStatusBarLightMode(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
    }

    public static void setStatusBarLightMode(Window window) {
        if (Build.VERSION.SDK_INT < 23 || window == null || window.getDecorView() == null) {
            return;
        }
        SystemUiUtils.appendSystemUiFlags(window, 8192);
        setMiuiStatusBarLightMode(window, true);
        setFlymeStatusBarLightMode(window, true);
    }

    public static void setStatusBarColorAdjustTextColor(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        setStatusBarColorAdjustTextColor(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"), i);
    }

    public static void setStatusBarColorAdjustTextColor(Window window, int i) {
        if (window == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        setStatusBarColor(window, i);
        adjustStatusBarTextColorBasedOnStatusColor(window, i);
    }

    public static void setStatusBarTransparentAdjustTextColor(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        setStatusBarTransparentAdjustTextColor(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"), i);
    }

    public static void setStatusBarTransparentAdjustTextColor(Window window, int i) {
        if (window == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        setStatusBarColor(window, 0);
        adjustStatusBarTextColorBasedOnStatusColor(window, i);
    }

    public static void adjustStatusBarTextColorBasedOnStatusColor(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        adjustStatusBarTextColorBasedOnStatusColor(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"), i);
    }

    public static void adjustStatusBarTextColorBasedOnStatusColor(Window window, int i) {
        if (window == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (isLightColor(i)) {
                setStatusBarColor(window, calculateStatusColor(i, 51));
            }
        } else if (isLightColor(i)) {
            setStatusBarLightMode(window);
        } else {
            setStatusBarDarkMode(window);
        }
    }

    public static boolean isLightColor(int i) {
        return 1.0d - ((((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d)) / 255.0d) < 0.22d;
    }

    public static void setStatusBarTransparentAdjustTextColorWithDefaultBaseColor(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        setStatusBarTransparentAdjustTextColorWithDefaultBaseColor(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
    }

    public static void setStatusBarTransparentAdjustTextColorWithDefaultBaseColor(Window window) {
        if (window == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        setStatusBarTransparentAdjustTextColor(window, -1);
    }

    public static void setStatusBarDarkMode(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        setStatusBarDarkMode(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
    }

    public static void setStatusBarDarkMode(Window window) {
        if (Build.VERSION.SDK_INT < 23 || window == null || window.getDecorView() == null) {
            return;
        }
        SystemUiUtils.clearSystemUiFlags(window, 8192);
        setMiuiStatusBarLightMode(window, false);
        setFlymeStatusBarLightMode(window, false);
    }

    private static boolean setFlymeStatusBarLightMode(Window window, boolean z) {
        if (window != null && DeviceUtil.isFlyme()) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (sMeizuDarkFlag == null) {
                    Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                    sMeizuDarkFlag = declaredField;
                    declaredField.setAccessible(true);
                }
                if (sMeizuFlags == null) {
                    Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                    sMeizuFlags = declaredField2;
                    declaredField2.setAccessible(true);
                }
                int i = sMeizuDarkFlag.getInt(null);
                int i2 = sMeizuFlags.getInt(attributes);
                sMeizuFlags.setInt(attributes, z ? i2 | i : (~i) & i2);
                window.setAttributes(attributes);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private static boolean setMiuiStatusBarLightMode(Window window, boolean z) {
        if (window == null) {
            return false;
        }
        try {
            if (!DeviceUtil.isMiui()) {
                return false;
            }
            Class<?> cls = window.getClass();
            Class forName = ZeusTransformUtils.forName("android.view.MiuiWindowManager$LayoutParams", "com.byted.broadcast.lite");
            if (sMiuiDarkMode == null || sSetExtraFlags == null) {
                Field field = forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE");
                sMiuiDarkMode = field;
                field.setAccessible(true);
                Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
                sSetExtraFlags = method;
                method.setAccessible(true);
            }
            int i = sMiuiDarkMode.getInt(forName);
            Method method2 = sSetExtraFlags;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z ? i : 0);
            objArr[1] = Integer.valueOf(i);
            method2.invoke(window, objArr);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int getCurrentStatusBarColor(Activity activity) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || Build.VERSION.SDK_INT < 21 || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null) {
            return -1;
        }
        return window.getStatusBarColor();
    }

    public static void setStatusBarColor(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        setStatusBarColor(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"), i);
    }

    public static void setStatusBarColor(Window window, int i) {
        if (window == null || Build.VERSION.SDK_INT < 21 || window.getStatusBarColor() == i) {
            return;
        }
        window.setStatusBarColor(i);
    }

    public static void setFitsSystemWindows(View view) {
        if (view == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.bytedance.android.livesdk.open.utils.ImmersedStatusBarUtils.1
            public WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                if (windowInsetsCompat.getSystemWindowInsetTop() != 0) {
                    windowInsetsCompat = windowInsetsCompat.replaceSystemWindowInsets(windowInsetsCompat.getSystemWindowInsetLeft(), 0, windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
                }
                return ViewCompat.onApplyWindowInsets(view2, windowInsetsCompat);
            }
        });
        ViewCompat.setFitsSystemWindows(view, true);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class ImmerseStatusBarView extends View {
        public ImmerseStatusBarView(Context context) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        }

        public ImmerseStatusBarView(Context context, AttributeSet attributeSet) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        }

        public ImmerseStatusBarView(Context context, AttributeSet attributeSet, int i) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        }
    }
}
