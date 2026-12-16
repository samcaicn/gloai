package com.bytedance.android.annie.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ResUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J!\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0014\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0006J\u0006\u0010\u001b\u001a\u00020\u0006J\u0006\u0010\u001c\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/annie/util/ResUtil;", "", "()V", "DIP_UPPER", "", "dp2Px", "", "dp", "dp2PxF", "getContext", "Landroid/app/Application;", "getDisplayMetrics", "Landroid/util/DisplayMetrics;", "getDrawable", "Landroid/graphics/drawable/Drawable;", "resId", "context", "Landroid/content/Context;", "getDrawable$annie_release", "getLargeFontScale", "getRealDisplayMetrics", "getRealScreenHeight", "activity", "Landroid/app/Activity;", "getResources", "Landroid/content/res/Resources;", "getScreenHeight", "getScreenWidth", "getStatusBarHeight", "px2Dp", "px", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.j.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ResUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final ResUtil f1589a = new ResUtil();

    private ResUtil() {
    }

    private final Application getContext() {
        if (AnnieEnv.f1249c.j()) {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    private final DisplayMetrics d() {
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

    public final int a(float f) {
        return (int) ((f * d().density) + 0.5f);
    }

    public final float a(int i) {
        return i / d().density;
    }

    public final int a() {
        return d().heightPixels;
    }

    public final int b() {
        return d().widthPixels;
    }

    public final int a(Activity activity) {
        return a((Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).heightPixels;
    }

    public final DisplayMetrics a(Context context) {
        WindowManager windowManager;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            windowManager = ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).getWindowManager();
        } else {
            if (context2 == null) {
                l.a();
            }
            Object systemService = context2.getSystemService("window");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.view.WindowManager");
            }
            windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(systemService, WindowManager.class, "com.byted.broadcast.lite");
        }
        if (windowManager == null) {
            return displayMetrics;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            Display defaultDisplay = windowManager.getDefaultDisplay();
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

    public final Resources getResources() {
        Resources resources;
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        if (application != null && (resources = ZeusTransformUtils.getResources(application, "com.byted.broadcast.lite")) != null) {
            return resources;
        }
        Resources system = Resources.getSystem();
        l.b(system, "Resources.getSystem()");
        return system;
    }

    public final float b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return 1.0f;
        }
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        l.b(resources, "context.resources");
        float f = resources.getConfiguration().fontScale;
        if (f > 1.3d) {
            return 1.3f;
        }
        return f;
    }

    public final int c() {
        Resources resources;
        Resources resources2;
        try {
            Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
            Integer num = null;
            Integer valueOf = (application == null || (resources2 = ZeusTransformUtils.getResources(application, "com.byted.broadcast.lite")) == null) ? null : Integer.valueOf(ZeusTransformUtils.getIdentifier(resources2, "status_bar_height", "dimen", "android", "com.byted.broadcast.lite"));
            if (valueOf == null || valueOf.intValue() <= 0) {
                return 0;
            }
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue();
            Application application2 = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
            if (application2 != null && (resources = ZeusTransformUtils.getResources(application2, "com.byted.broadcast.lite")) != null) {
                num = Integer.valueOf(resources.getDimensionPixelSize(intValue));
            }
            if (num == null) {
                l.a();
            }
            return num.intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public final Drawable a(int i, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        return ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDrawable(i);
    }
}
