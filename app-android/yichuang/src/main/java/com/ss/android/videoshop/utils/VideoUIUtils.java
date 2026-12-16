package com.ss.android.videoshop.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AbsListView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.Logger;
import com.ss.android.videoshop.log.VideoLogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoUIUtils {
    private static int SCREEN_HEIGHT;
    private static int SCREEN_WIDTH;

    public static int getScreenPortraitWidth(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return 0;
        }
        Configuration configuration = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getConfiguration();
        if (configuration != null && configuration.orientation == 2) {
            return getScreenHeight(context2);
        }
        return getScreenWidth(context2);
    }

    public static int getScreenPortraitHeight(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return 0;
        }
        Configuration configuration = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getConfiguration();
        if (configuration != null && configuration.orientation == 2) {
            return getScreenWidth(context2);
        }
        return getScreenHeight(context2);
    }

    public static int getScreenHeight(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int i = 0;
        if (context2 == null) {
            return 0;
        }
        if (SCREEN_HEIGHT <= 0) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(context2), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
                if (Build.VERSION.SDK_INT >= 17 && activity != null) {
                    activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                } else {
                    displayMetrics = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics();
                }
                if (displayMetrics != null) {
                    i = Math.max(displayMetrics.heightPixels, displayMetrics.widthPixels);
                }
                SCREEN_HEIGHT = i;
            } catch (Exception unused) {
            }
        }
        return SCREEN_HEIGHT;
    }

    public static Activity getActivity(Context context) {
        Object wrapperContextForParams = ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        while (true) {
            Context context2 = (Context) wrapperContextForParams;
            if (!ZeusTransformUtils.instanceOf(context2, ContextWrapper.class)) {
                return null;
            }
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                return (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite");
            }
            wrapperContextForParams = ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        }
    }

    public static int getScreenWidth(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        int i = 0;
        if (context2 == null) {
            return 0;
        }
        if (SCREEN_WIDTH <= 0) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(context2), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
                if (Build.VERSION.SDK_INT >= 17 && activity != null) {
                    activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                } else {
                    displayMetrics = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics();
                }
                if (displayMetrics != null) {
                    i = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                SCREEN_WIDTH = i;
            } catch (Exception unused) {
            }
        }
        return SCREEN_WIDTH;
    }

    public static boolean isInListView(View view) {
        if (view == null) {
            return false;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (ZeusTransformUtils.instanceOf(parent, AbsListView.class)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isInRecyclerView(View view) {
        if (view == null) {
            return false;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            try {
                if (ZeusTransformUtils.instanceOf(parent, RecyclerView.class)) {
                    return true;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    public static boolean isFixedOrientationLandscape(int i) {
        return i == 0 || i == 6 || i == 8 || (Build.VERSION.SDK_INT >= 18 && i == 11);
    }

    public static boolean isFixedOrientationPortrait(int i) {
        if (i == 1 || i == 7 || i == 9) {
            return true;
        }
        return Build.VERSION.SDK_INT >= 18 && i == 12;
    }

    public static boolean isFixedOrientation(int i) {
        return isFixedOrientationLandscape(i) || isFixedOrientationPortrait(i) || (Build.VERSION.SDK_INT >= 18 && i == 14);
    }

    public static int getCurrentOrientation(Context context) {
        try {
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            WindowManager windowManager = activity != null ? activity.getWindowManager() : null;
            if (windowManager != null) {
                int rotation = windowManager.getDefaultDisplay().getRotation();
                if (rotation == 0) {
                    return 1;
                }
                if (rotation == 1) {
                    return 0;
                }
                if (rotation != 2) {
                    return rotation != 3 ? -1 : 8;
                }
                return 9;
            }
        } catch (Exception unused) {
        }
        return -1;
    }

    public static int getCurrentUiFlags(Context context) {
        Window window;
        View decorView;
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoCommonUtils.safeCastActivity((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null || (window = ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite")) == null || (decorView = window.getDecorView()) == null) {
            return -1;
        }
        return decorView.getSystemUiVisibility();
    }

    public static void ensureDetachFromParent(View view) {
        if (view == null || view.getParent() == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            VideoLogger.e("VideoUIUtils", "parent isnot ViewGroup. view.context: " + ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) + ", parent: " + parent);
            return;
        }
        try {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView(view);
        } catch (Exception e2) {
            Logger.throwException(e2);
            VideoLogger.e("VideoUIUtils", "first remove crash. view.context: " + ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) + ", parent: " + parent);
        }
        ViewParent parent2 = view.getParent();
        if (ZeusTransformUtils.instanceOf(parent2, ViewGroup.class)) {
            try {
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite")).endViewTransition(view);
                ((ViewGroup) ZeusTransformUtils.preCheckCast(parent2, ViewGroup.class, "com.byted.broadcast.lite")).removeView(view);
            } catch (Exception e3) {
                Logger.throwException(e3);
                VideoLogger.e("VideoUIUtils", "second remove crash. view.context: " + ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) + ", parent: " + parent2);
            }
        }
    }

    public static void resetStaticWidthAndHeight() {
        SCREEN_HEIGHT = 0;
        SCREEN_WIDTH = 0;
    }
}
