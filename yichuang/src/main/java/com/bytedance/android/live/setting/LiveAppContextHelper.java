package com.bytedance.android.live.setting;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveAppContextHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/setting/LiveAppContextHelper;", "", "()V", "getApplicationUsingReflection", "Landroid/content/Context;", "getContext", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.k.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveAppContextHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveAppContextHelper f4302a = new LiveAppContextHelper();

    private LiveAppContextHelper() {
    }

    public final Context getContext() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveSettingManager.f4305a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            return context;
        }
        Log.e("AppContextHelper", "AppContextHelper context is not inject.", new Throwable());
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
    }

    private final Context a() {
        Application application = null;
        try {
            Object invoke = ZeusTransformUtils.forName("android.app.ActivityThread", "com.byted.broadcast.lite").getMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
            if (!ZeusTransformUtils.instanceOf(invoke, Application.class)) {
                invoke = null;
            }
            application = (Application) ZeusTransformUtils.preCheckCast(invoke, Application.class, "com.byted.broadcast.lite");
        } catch (Throwable unused) {
            Log.e("AppContextHelper", "AppContextHelper getApplicationUsingReflection error.", new Throwable());
        }
        return (Context) ZeusTransformUtils.preCheckCast(application, Context.class, "com.byted.broadcast.lite");
    }
}
