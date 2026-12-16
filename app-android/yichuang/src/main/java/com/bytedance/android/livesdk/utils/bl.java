package com.bytedance.android.livesdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ScreenUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class bl {
    public static boolean a(Activity activity) {
        return a(ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static boolean a(Window window) {
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(window.getDecorView(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                int id = viewGroup.getChildAt(i).getId();
                if (id != -1 && "navigationBarBackground".equals(com.bytedance.android.live.core.utils.an.getResources().getResourceEntryName(id)) && viewGroup.getChildAt(i).getVisibility() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int a() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    public static int b() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public static int a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Resources resources = ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int identifier = ZeusTransformUtils.getIdentifier(resources, "navigation_bar_height", "dimen", "android", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
        Rect rect = new Rect();
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDecorView().getWindowVisibleDisplayFrame(rect);
            return Math.min(Math.max((c(context2) - com.bytedance.android.live.core.utils.an.c()) - rect.height(), 0), dimensionPixelSize);
        }
        if (b(context2)) {
            return dimensionPixelSize;
        }
        return 0;
    }

    public static boolean b(Context context) {
        Resources resources = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int identifier = ZeusTransformUtils.getIdentifier(resources, "config_showNavigationBar", "bool", "android", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z = false;
        boolean z2 = identifier > 0 ? resources.getBoolean(identifier) : false;
        try {
            Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(forName.getMethod("get", String.class).invoke(forName, "qemu.hw.mainkeys"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!"1".equals(str)) {
                z = Room.USER_FROM_TIMELINE.equals(str) ? true : z2;
            }
            return z;
        } catch (Exception unused) {
            return z2;
        }
    }

    public static int c(Context context) {
        WindowManager windowManager;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            windowManager = ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getWindowManager();
        } else {
            windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("window"), WindowManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            ZeusTransformUtils.forName("android.view.Display", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("getRealMetrics", DisplayMetrics.class).invoke(defaultDisplay, displayMetrics);
            return displayMetrics.heightPixels;
        } catch (Exception e) {
            int a = a();
            e.printStackTrace();
            return a;
        }
    }

    public static int d(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Rect rect = new Rect();
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDecorView().getWindowVisibleDisplayFrame(rect);
        }
        return rect.height();
    }
}
