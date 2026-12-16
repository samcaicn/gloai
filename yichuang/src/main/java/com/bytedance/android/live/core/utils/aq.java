package com.bytedance.android.live.core.utils;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: StatusBarUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class aq {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f3611a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f3612b;

    /* renamed from: c, reason: collision with root package name */
    private static int f3613c;

    public static void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 21) {
            b(activity2);
        }
    }

    public static void b(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || n.a(activity2)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            c(activity2);
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setFlags(1024, 1024);
            ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getDecorView().setSystemUiVisibility(4);
            ActionBar actionBar = activity2.getActionBar();
            if (actionBar != null) {
                actionBar.hide();
                return;
            }
            return;
        }
        ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setFlags(1024, 1024);
    }

    public static void c(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setFlags(1024, 1024);
        e(activity2);
    }

    public static int d(Activity activity) {
        return ZeusTransformUtils.getResources((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"));
    }

    public static void e(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 21) {
            ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setStatusBarColor(d(activity2));
        } else if (Build.VERSION.SDK_INT >= 19) {
            com.bytedance.android.live.uikit.b.a.a(activity2, d(activity2));
        }
    }

    public static int a(Context context) {
        Resources resources = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        return resources.getDimensionPixelSize(ZeusTransformUtils.getIdentifier(resources, "status_bar_height", "dimen", "android", "com.byted.broadcast.lite"));
    }

    public static void a(int i) {
        f3613c = i;
    }

    public static int a() {
        return f3613c;
    }

    public static boolean b() {
        return f3613c == 0;
    }

    static {
        f3611a = Build.VERSION.SDK_INT >= 19;
        f3612b = false;
    }
}
