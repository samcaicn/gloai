package com.bytedance.android.annie.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;
import kotlin.u;

/* compiled from: ScreenUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ\u0017\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\fJ\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0012J\r\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0014J\r\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001cJ\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001eJ\r\u0010\u001f\u001a\u00020\u0004H\u0000¢\u0006\u0002\b J\r\u0010!\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\"J\r\u0010#\u001a\u00020\u0004H\u0000¢\u0006\u0002\b$J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b&J\u0010\u0010%\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(H\u0002J\u001d\u0010)\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u0004H\u0000¢\u0006\u0002\b+R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/android/annie/util/ScreenUtils;", "", "()V", "ADAPTATION_SCALED_HEIGHT", "", "ADAPTATION_SCALED_WIDTH", "checkDeviceHasNavigationBar", "", "context", "Landroid/content/Context;", "checkDeviceHasNavigationBar$annie_release", "getApplicationScreenHeight", "getApplicationScreenHeight$annie_release", "getContext", "Landroid/app/Application;", "getDisplayMetrics", "Landroid/util/DisplayMetrics;", "getFullScreenHeight", "getFullScreenHeight$annie_release", "getNavBarHeight", "getNavBarHeight$annie_release", "getPortraitWidth", "getPortraitWidth$annie_release", "getRealDisplayMetrics", "activity", "Landroid/app/Activity;", "getRealNavigationBarHeight", "getRealScreenHeight", "getRealScreenHeight$annie_release", "getRealScreenWidth", "getRealScreenWidth$annie_release", "getScreenHeight", "getScreenHeight$annie_release", "getScreenWidth", "getScreenWidth$annie_release", "getStatusBarHeight", "getStatusBarHeight$annie_release", "isNavBarVisible", "isNavBarVisible$annie_release", "window", "Landroid/view/Window;", "supportFullScreen", "bottomToolHeight", "supportFullScreen$annie_release", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.j.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ScreenUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final ScreenUtils f1597a = new ScreenUtils();

    private ScreenUtils() {
    }

    public final int a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Rect rect = new Rect();
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            Window window = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            l.b(window, "context.window");
            window.getDecorView().getWindowVisibleDisplayFrame(rect);
        }
        return rect.height();
    }

    public final boolean b(Context context) {
        Object invoke;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        int identifier = ZeusTransformUtils.getIdentifier(resources, "config_showNavigationBar", "bool", "android", "com.byted.broadcast.lite");
        boolean z = identifier > 0 ? resources.getBoolean(identifier) : false;
        try {
            Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", "com.byted.broadcast.lite");
            invoke = forName.getMethod("get", String.class).invoke(forName, "qemu.hw.mainkeys");
        } catch (Exception unused) {
        }
        if (invoke == null) {
            throw new u("null cannot be cast to non-null type kotlin.String");
        }
        String str = (String) ZeusTransformUtils.preCheckCast(invoke, String.class, "com.byted.broadcast.lite");
        if (l.a("1", str)) {
            return false;
        }
        if (l.a("0", str)) {
            return true;
        }
        return z;
    }

    public final int c(Context context) {
        WindowManager windowManager;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        try {
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                windowManager = ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).getWindowManager();
                l.b(windowManager, "context.windowManager");
            } else {
                Object systemService = context2.getSystemService("window");
                if (systemService == null) {
                    throw new u("null cannot be cast to non-null type android.view.WindowManager");
                }
                windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(systemService, WindowManager.class, "com.byted.broadcast.lite");
            }
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            try {
                Class forName = ZeusTransformUtils.forName("android.view.Display", "com.byted.broadcast.lite");
                l.b(forName, "Class.forName(\"android.view.Display\")");
                forName.getMethod("getRealMetrics", DisplayMetrics.class).invoke(defaultDisplay, displayMetrics);
                return displayMetrics.heightPixels;
            } catch (Exception e) {
                int b2 = b();
                e.printStackTrace();
                return b2;
            }
        } catch (Exception unused) {
            return b();
        }
    }

    public final int a() {
        Resources resources = ZeusTransformUtils.getResources(ResUtil.f1589a, "com.byted.broadcast.lite");
        int identifier = ZeusTransformUtils.getIdentifier(resources, "status_bar_height", "dimen", "android", "com.byted.broadcast.lite");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final int b() {
        return c().heightPixels;
    }

    private final Application getContext() {
        if (AnnieEnv.f1249c.j()) {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    private final DisplayMetrics c() {
        Context context;
        Resources resources;
        DisplayMetrics displayMetrics;
        d<Boolean> dVar = a.S;
        l.b(dVar, "AnnieConfigSettingKeys.ANNIE_METRICS_ADAPTER");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            Resources system = Resources.getSystem();
            l.b(system, "Resources.getSystem()");
            DisplayMetrics displayMetrics2 = system.getDisplayMetrics();
            l.b(displayMetrics2, "Resources.getSystem().displayMetrics");
            return displayMetrics2;
        }
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        if (application != null && (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(application.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null && (resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite")) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            return displayMetrics;
        }
        Resources system2 = Resources.getSystem();
        l.b(system2, "Resources.getSystem()");
        DisplayMetrics displayMetrics3 = system2.getDisplayMetrics();
        l.b(displayMetrics3, "Resources.getSystem().displayMetrics");
        return displayMetrics3;
    }

    public final int a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        return c(activity2).heightPixels;
    }

    public final int b(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        return c(activity2).widthPixels;
    }

    private final DisplayMetrics c(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            WindowManager windowManager = activity2.getWindowManager();
            l.b(windowManager, "activity.windowManager");
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            WindowManager windowManager2 = activity2.getWindowManager();
            l.b(windowManager2, "activity.windowManager");
            Display defaultDisplay = windowManager2.getDefaultDisplay();
            try {
                Class forName = ZeusTransformUtils.forName("android.view.Display", "com.byted.broadcast.lite");
                l.b(forName, "Class.forName(\"android.view.Display\")");
                forName.getMethod("getRealMetrics", DisplayMetrics.class).invoke(defaultDisplay, displayMetrics);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return displayMetrics;
    }

    public final int d(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return 0;
        }
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        int identifier = ZeusTransformUtils.getIdentifier(resources, "navigation_bar_height", "dimen", "android", "com.byted.broadcast.lite");
        int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
        Rect rect = new Rect();
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            Window window = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            l.b(window, "context.window");
            window.getDecorView().getWindowVisibleDisplayFrame(rect);
            return RangesKt.coerceAtMost(RangesKt.coerceAtLeast((c(context2) - a()) - rect.height(), 0), dimensionPixelSize);
        }
        if (b(context2)) {
            return dimensionPixelSize;
        }
        return 0;
    }
}
