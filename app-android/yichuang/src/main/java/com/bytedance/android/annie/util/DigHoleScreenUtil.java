package com.bytedance.android.annie.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.bytedance.android.annie.AnnieEnv;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: DigHoleScreenUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007J\"\u0010\n\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0007¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/util/DigHoleScreenUtil;", "", "()V", "isAllScreenForAndroidP", "", "activityContext", "Landroid/content/Context;", "isCutOut", "context", "isDigHole", "isNeedStatusBarAdapt", "isPortrait", "isAnchor", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.j.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DigHoleScreenUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final DigHoleScreenUtil f1581a = new DigHoleScreenUtil();

    private DigHoleScreenUtil() {
    }

    @JvmStatic
    public static final boolean a(Context context, boolean z, boolean z2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!StatusBarUtils.a() || !StatusBarUtils.f1598a.b()) {
            return a(context2);
        }
        if (!z || z2) {
            return a(context2);
        }
        return true;
    }

    @JvmStatic
    public static final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        DigHoleScreenUtil digHoleScreenUtil = f1581a;
        return digHoleScreenUtil.b(context2) || AnnieEnv.f1249c.e().getE() || digHoleScreenUtil.c(context2);
    }

    private final boolean b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class) || Build.VERSION.SDK_INT < 28) {
            return false;
        }
        Window window = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        l.b(window, "activityContext.window");
        View decorView = window.getDecorView();
        try {
            Object invoke = decorView.getClass().getMethod("getRootWindowInsets", new Class[0]).invoke(decorView, new Object[0]);
            Object invoke2 = invoke.getClass().getDeclaredMethod("getDisplayCutout", new Class[0]).invoke(invoke, new Object[0]);
            Object invoke3 = invoke2.getClass().getMethod("getBoundingRects", new Class[0]).invoke(invoke2, new Object[0]);
            if (invoke3 == null) {
                throw new u("null cannot be cast to non-null type kotlin.collections.List<android.graphics.Rect>");
            }
            List list = (List) ZeusTransformUtils.preCheckCast(invoke3, List.class, "com.byted.broadcast.lite");
            return list != null && list.size() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private final boolean c(Context context) {
        try {
            Resources resources = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            int identifier = ZeusTransformUtils.getIdentifier(resources, "config_mainBuiltInDisplayCutout", "string", "android", "com.byted.broadcast.lite");
            String string = identifier > 0 ? resources.getString(identifier) : null;
            if (string != null) {
                return !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"));
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
